[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)] [string]$Tags,
    [Parameter(Mandatory = $true)] [string]$LogName,
    [string]$Config = 'local_android_emulator_Mobile_App',
    [string]$Environment = 'UAT',
    [int]$AppiumPort = 4725,
    # Keeps the app on its current screen (forceAppLaunch=false) through a
    # temporary config, for scenarios that start from the authenticated Home
    # screen instead of the login screen.
    [switch]$NoAppRelaunch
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
if (!((adb.exe devices) -match '^emulator-5554\s+device$')) {
    throw 'Dedicated emulator emulator-5554 is not connected.'
}

$configName = $Config
$configPath = Join-Path $repoRoot "config\mobile\$configName.properties"
if (!(Test-Path $configPath)) { throw "Config '$Config' was not found under config\mobile." }
if ($NoAppRelaunch) {
    $configName = 'local_android_tmp_' + [guid]::NewGuid().ToString('N')
    $configPath = Join-Path $repoRoot "config\mobile\$configName.properties"
    (Get-Content (Join-Path $repoRoot "config\mobile\$Config.properties")) `
        -replace '^forceAppLaunch=true$', 'forceAppLaunch=false' |
        Set-Content -LiteralPath $configPath -Encoding ASCII
}

$server = $null
$appiumUrl = "http://127.0.0.1:$AppiumPort"
$logPath = Join-Path $androidToolsRoot $LogName
try {
    $status = $null
    try { $status = Invoke-RestMethod "$appiumUrl/status" -TimeoutSec 3 } catch { }
    if (!$status.value.ready) {
        $server = Start-Process -FilePath (Get-Command node.exe).Source -ArgumentList @(
            ('"' + $appiumMain + '"'), '--address', '127.0.0.1', '--port', "$AppiumPort",
            '--log', ('"' + (Join-Path $androidToolsRoot "$LogName-appium.log") + '"')
        ) -WindowStyle Hidden -PassThru `
            -RedirectStandardOutput (Join-Path $androidToolsRoot "$LogName-appium.stdout.log") `
            -RedirectStandardError (Join-Path $androidToolsRoot "$LogName-appium.stderr.log")
        for ($attempt = 0; $attempt -lt 60; $attempt++) {
            if ($server.HasExited) { throw 'Appium exited during startup. Check the .local appium logs.' }
            try { $status = Invoke-RestMethod "$appiumUrl/status" -TimeoutSec 2 } catch { }
            if ($status.value.ready) { break }
            Start-Sleep -Seconds 1
        }
        if (!$status.value.ready) { throw "Appium did not become ready on port $AppiumPort." }
    }

    Push-Location $repoRoot
    try {
        Write-Host "Running tags=$Tags config=$configName env=$Environment (log: $logPath)"
        # Maven writes progress to stderr; keep it flowing into the log instead of
        # letting PowerShell treat it as a terminating error.
        $ErrorActionPreference = 'Continue'
        & mvn.cmd --batch-mode --no-transfer-progress test `
            '-Dapp=Happy_Path_Patient_Mobile_App' '-Drunner=AndroidMobileCukes' `
            '-Dexecution_type=webmobile' "-Dconfig=$configName" "-Denv=$Environment" `
            '-Dbrowser_name=chrome' '-Dremote_ip=127.0.0.1' "-Dremote_port=$AppiumPort" `
            "-Dextent.reporter.spark.out=reports/Extent-Report/$LogName.html" `
            "-Dcucumber.filter.tags=$Tags" 2>&1 | Tee-Object -FilePath $logPath
        $result = $LASTEXITCODE
        $ErrorActionPreference = 'Stop'
    } finally { Pop-Location }
} finally {
    if ($server -and !$server.HasExited) { Stop-Process -Id $server.Id }
    if ($NoAppRelaunch -and (Test-Path $configPath)) { Remove-Item -LiteralPath $configPath }
}
exit $result
