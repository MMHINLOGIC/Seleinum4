$androidToolsRoot = Join-Path (Split-Path $PSScriptRoot -Parent | Split-Path -Parent) '.local\android-test-tools'
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
$env:ANDROID_HOME = Join-Path $androidToolsRoot 'android-sdk'
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:APPIUM_HOME = Join-Path $androidToolsRoot 'appium-home'
$env:ANDROID_USER_HOME = Join-Path $androidToolsRoot 'android-user-home'
$env:ANDROID_AVD_HOME = Join-Path $env:ANDROID_USER_HOME 'avd'
$env:MAVEN_HOME = Join-Path $androidToolsRoot 'apache-maven-3.9.9'
$env:PATH = (@(
    "$env:JAVA_HOME\bin"
    "$env:MAVEN_HOME\bin"
    "$env:ANDROID_HOME\platform-tools"
    "$env:ANDROID_HOME\emulator"
    "$env:ANDROID_HOME\cmdline-tools\latest\bin"
) -join ';') + ';' + $env:PATH

