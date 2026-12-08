[CmdletBinding()]
param(
    [string]$DeviceSerial,
    [string]$ApkPath,
    [string]$Environment = 'QA',
    [string]$Tags = '@HAPPY_PATH_MOBILE',
    [int]$AppiumPort = 4725,
    [switch]$CheckSetup,
    [switch]$LaunchOnly
)

$ErrorActionPreference = 'Stop'
. (Join-Path $PSScriptRoot 'Android-Environment.ps1')
$repoRoot = Split-Path $PSScriptRoot -Parent
$appiumMain = Join-Path $env:APPDATA 'npm\node_modules\appium\build\lib\main.js'
foreach ($tool in 'java.exe', 'mvn.cmd', 'adb.exe', 'node.exe') {
    Get-Command $tool -ErrorAction Stop | Out-Null
}
if (!(Test-Path $appiumMain)) { throw 'Appium is not installed in the expected npm location.' }
if (!(Test-Path "$env:APPIUM_HOME\node_modules\appium-uiautomator2-driver\package.json")) {
    throw 'UiAutomator2 is not installed in the Seleinum4 Appium home.'
}

$devices = @(& adb.exe devices | Where-Object { $_ -match '^\S+\s+device$' } | ForEach-Object { ($_ -split '\s+')[0] })
if ($LASTEXITCODE -ne 0) { throw 'ADB could not list devices.' }
if (!$DeviceSerial -and $devices.Count -eq 0) {
    & (Join-Path $PSScriptRoot 'Start-AndroidEmulator.ps1') -ShowWindow
    if ($LASTEXITCODE -ne 0) { throw 'Could not start the Android emulator.' }
    $devices = @(& adb.exe devices | Where-Object { $_ -match '^\S+\s+device$' } | ForEach-Object { ($_ -split '\s+')[0] })
}
if (!$DeviceSerial) {
    if ($devices.Count -ne 1) { throw "Expected one ready Android device; found $($devices.Count). Connect/unlock a test phone and approve USB debugging, or boot the emulator. Use -DeviceSerial when several devices are connected." }
    $DeviceSerial = $devices[0]
}
if ($DeviceSerial -notin $devices) { throw "Android device '$DeviceSerial' is not connected and authorized." }
$version = (& adb.exe -s $DeviceSerial shell getprop ro.build.version.release).Trim()
if ($LASTEXITCODE -ne 0) { throw 'Could not read the Android version.' }
if ($CheckSetup) {
    Write-Host "Android tools ready. Device: $DeviceSerial; Android: $version"
    & mvn.cmd --version
    exit $LASTEXITCODE
}

if ($ApkPath) {
    $ApkPath = (Resolve-Path -LiteralPath $ApkPath).Path
    & adb.exe -s $DeviceSerial install -r -g $ApkPath
    if ($LASTEXITCODE -ne 0) { throw 'APK installation failed. No app was uninstalled.' }
}
$installed = & adb.exe -s $DeviceSerial shell pm path managemyhealth.co.nz
if ($LASTEXITCODE -ne 0 -or !($installed -match '^package:')) {
    throw 'ManageMyHealth is not installed. Pass -ApkPath with your Android test APK.'
}

$configName = 'local_android_test_device'
$configPath = Join-Path $repoRoot "config\mobile\$configName.properties"
@(
    'platformName=Android'
    'automationName=UiAutomator2'
    "deviceName=$DeviceSerial"
    "udid=$DeviceSerial"
    "platformVersion=$version"
    'appPackage=managemyhealth.co.nz'
    'appActivity=managemyhealth.co.nz.MainActivity'
    'autoGrantPermissions=true'
    'noReset=true'
    'forceAppLaunch=true'
) | Set-Content -LiteralPath $configPath -Encoding ASCII

$server = $null
$appiumUrl = "http://127.0.0.1:$AppiumPort"
$statusUrl = "$appiumUrl/status"
try {
    $status = $null
    try { $status = Invoke-RestMethod $statusUrl -TimeoutSec 3 } catch { }
    if ($status.value.ready) { throw "Port $AppiumPort already has an Appium server. Use -AppiumPort with a free port so this launcher can start its configured server." }
    if (!$status.value.ready) {
        $server = Start-Process -FilePath (Get-Command node.exe).Source -ArgumentList @(
            ('"' + $appiumMain + '"'), '--address', '127.0.0.1', '--port', "$AppiumPort",
            '--log', ('"' + (Join-Path $androidToolsRoot 'appium-server.log') + '"')
        ) -WindowStyle Hidden -PassThru `
            -RedirectStandardOutput (Join-Path $androidToolsRoot 'appium-server.stdout.log') `
            -RedirectStandardError (Join-Path $androidToolsRoot 'appium-server.stderr.log')
        for ($attempt = 0; $attempt -lt 60; $attempt++) {
            if ($server.HasExited) { throw 'Appium exited. Check .local/android-test-tools/appium-server.log.' }
            try { $status = Invoke-RestMethod $statusUrl -TimeoutSec 2 } catch { }
            if ($status.value.ready) { break }
            Start-Sleep -Seconds 1
        }
        if (!$status.value.ready) { throw "Appium did not become ready on port $AppiumPort." }
    }
    if ($LaunchOnly) {
        $sessionId = $null
        try {
            $body = @{ capabilities = @{ alwaysMatch = @{
                platformName = 'Android'
                'appium:automationName' = 'UiAutomator2'
                'appium:udid' = $DeviceSerial
                'appium:deviceName' = $DeviceSerial
                'appium:platformVersion' = $version
                'appium:appPackage' = 'managemyhealth.co.nz'
                'appium:appActivity' = 'managemyhealth.co.nz.MainActivity'
                'appium:noReset' = $true
                'appium:forceAppLaunch' = $true
                'appium:autoGrantPermissions' = $true
            }; firstMatch = @(@{}) } } | ConvertTo-Json -Depth 6
            $session = Invoke-RestMethod "$appiumUrl/session" -Method Post `
                -ContentType 'application/json' -Body $body -TimeoutSec 180
            $sessionId = $session.value.sessionId
            if (!$sessionId) { throw 'Appium did not return an Android session.' }
            Start-Sleep -Seconds 8
            $baseUrl = "$appiumUrl/session/$sessionId"
            $source = Invoke-RestMethod "$baseUrl/source" -TimeoutSec 30
            $source.value | Set-Content (Join-Path $androidToolsRoot 'android-login-source.xml') -Encoding UTF8
            $screenshot = Invoke-RestMethod "$baseUrl/screenshot" -TimeoutSec 30
            $screenshotPath = Join-Path $androidToolsRoot 'android-login.png'
            [IO.File]::WriteAllBytes($screenshotPath, [Convert]::FromBase64String($screenshot.value))
            Write-Host "App launched on $DeviceSerial. Screenshot: $screenshotPath"
        } finally {
            if ($sessionId) { Invoke-RestMethod "$appiumUrl/session/$sessionId" -Method Delete -TimeoutSec 30 | Out-Null }
        }
        return
    }
    Push-Location $repoRoot
    try {
        & mvn.cmd --batch-mode --no-transfer-progress test `
            '-Dapp=Happy_Path_Patient_Mobile_App' '-Drunner=AndroidMobileCukes' `
            '-Dexecution_type=webmobile' "-Dconfig=$configName" "-Denv=$Environment" `
            '-Dbrowser_name=chrome' '-Dremote_ip=127.0.0.1' "-Dremote_port=$AppiumPort" `
            "-Dextent.reporter.spark.out=reports/Extent-Report/Android-$Environment-Results.html" `
            "-Dcucumber.filter.tags=$Tags"
        $result = $LASTEXITCODE
    } finally { Pop-Location }
} finally {
    if ($server -and !$server.HasExited) { Stop-Process -Id $server.Id }
}
exit $result
