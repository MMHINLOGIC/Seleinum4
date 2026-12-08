[CmdletBinding()]
param([string]$Name = 'Seleinum4_Android_16', [switch]$ShowWindow)

$ErrorActionPreference = 'Stop'
. (Join-Path $PSScriptRoot 'Android-Environment.ps1')
$available = @(& emulator.exe -list-avds)
if ($Name -notin $available) { throw "Android virtual device '$Name' is not installed." }
$serial = 'emulator-5554'
$state = & adb.exe devices
if (!($state -match "^$serial\s+device$")) {
    if ($state -match "^$serial\s+") { throw "$serial is present but not ready. Check the existing emulator." }
    $emulatorArgs = @(
        '-avd', $Name, '-port', '5554', '-no-audio',
        '-no-boot-anim', '-gpu', 'swiftshader', '-memory', '2048', '-no-snapshot'
    )
    $launchOptions = @{
        FilePath = (Get-Command emulator.exe).Source
        RedirectStandardOutput = Join-Path $androidToolsRoot 'emulator.stdout.log'
        RedirectStandardError = Join-Path $androidToolsRoot 'emulator.stderr.log'
    }
    if ($ShowWindow) {
        # Reuse the current console so only the emulator GUI opens a new window.
        $launchOptions.NoNewWindow = $true
    } else {
        $emulatorArgs += '-no-window'
        $launchOptions.WindowStyle = 'Hidden'
    }
    Start-Process @launchOptions -ArgumentList $emulatorArgs | Out-Null
}
for ($attempt = 0; $attempt -lt 180; $attempt++) {
    $booted = & adb.exe -s $serial shell getprop sys.boot_completed 2>$null
    if ($LASTEXITCODE -eq 0 -and "$booted".Trim() -eq '1') {
        Write-Host "Android emulator ready: $serial ($Name)"
        exit 0
    }
    Start-Sleep -Seconds 2
}
throw 'Android emulator did not finish booting. Check .local/android-test-tools/emulator.stderr.log.'
