# Mobile Emulator Setup

How to run the MMH patient mobile app tests (`Happy_Path_Patient_Mobile_App`) on an Android emulator instead of a real phone.

Total time for a first setup: about 1 hour (mostly downloads). After that, each run only needs the steps in [Every run](#every-run).

## What you need

| Item | Version used | Check with |
|---|---|---|
| Windows PC | 16 GB RAM or more, Intel/AMD CPU with virtualization | Task Manager > Performance > CPU > "Virtualization: Enabled" |
| Java JDK | 17 | `java -version` |
| Maven | 3.x | `mvn -v` |
| Node.js | 22 | `node --version` |
| Appium | 2.x (2.17.1) | `appium --version` |
| Appium UiAutomator2 driver | 4.x (4.2.0) | `appium driver list --installed` |
| Android SDK | current command-line tools, platform-tools, emulator | `sdkmanager --list_installed` |

Appium and the UiAutomator2 driver, if missing:

```
npm install -g appium
appium driver install uiautomator2
```

## One-time setup

### 1. Install the Android SDK tools

The SDK folder used by this framework is `C:\AppiumSDK`.

1. Download **Android SDK Command-line Tools (Windows)** from https://developer.android.com/studio#command-tools (or install Android Studio, which includes them).
2. Unzip it so the tools end up in `C:\AppiumSDK\cmdline-tools\latest\bin`.
3. Install the packages:

```
cd C:\AppiumSDK\cmdline-tools\latest\bin
android --no-metrics --sdk=C:\AppiumSDK sdk install platform-tools emulator platforms/android-34 system-images/android-34/google_apis_playstore/x86_64
```

Command-line Tools 24 and later replace `sdkmanager` with the `android` command: package names use `/` instead of `;`, licenses no longer need a separate `--licenses` step, and `--no-metrics` stops usage data being sent to Google. `sdkmanager.bat` still exists but splits package names at `;`, so `platforms;android-34` and the system image are not installed through it.

With older Command-line Tools (before 24) use:

```
sdkmanager --licenses
sdkmanager "platform-tools" "emulator" "platforms;android-34" "system-images;android-34;google_apis_playstore;x86_64"
```

Use the `google_apis_playstore` image to install the MMH app from the Play Store. If you have the MMH APK file, `system-images/android-34/google_apis/x86_64` is enough.

Check what is installed: `android --sdk=C:\AppiumSDK sdk list`

### 2. Set the environment variables

In Windows > Edit the system environment variables > Environment Variables:

| Variable | Value |
|---|---|
| `ANDROID_HOME` | `C:\AppiumSDK` |
| `ANDROID_SDK_ROOT` | `C:\AppiumSDK` |
| `JAVA_HOME` | `C:\Program Files\Java\jdk-17` |
| `Path` (add) | `C:\AppiumSDK\platform-tools`, `C:\AppiumSDK\emulator`, `C:\AppiumSDK\cmdline-tools\latest\bin` |

Open a new terminal afterwards and check `adb version`. It should show a current version (1.0.41 or later).

### 3. Turn on hardware acceleration

Windows virtualization security (Hyper-V) runs on these machines, so the emulator uses the **Windows Hypervisor Platform (WHPX)**. In PowerShell **as administrator**:

```
Enable-WindowsOptionalFeature -Online -FeatureName HypervisorPlatform
```

Restart the PC, then check:

```
emulator -accel-check
```

It should report that WHPX is installed and usable.

### 4. Create the emulator (AVD)

```
avdmanager create avd -n MMH_Pixel7_API34 -k "system-images;android-34;google_apis_playstore;x86_64" -d pixel_7
```

Edit `C:\Users\<you>\.android\avd\MMH_Pixel7_API34.avd\config.ini` and set:

```
hw.ramSize=4096
hw.keyboard=yes
```

### 5. Start the emulator

```
emulator -avd MMH_Pixel7_API34 -gpu swiftshader_indirect -no-snapshot-load
```

`-gpu swiftshader_indirect` is needed when you are connected through Remote Desktop. Wait for the Android home screen, then check:

```
adb devices
```

It should list `emulator-5554   device`.

### 6. Install the MMH app

Either:
- **Play Store image**: open Play Store on the emulator, sign in with a Google account and install **Manage My Health**; or
- **APK file**: the MMH builds are kept in `config/Mobile_App_Build/` (for example `Dev-V8.8.2-R1.apk`). Install with `adb -s emulator-5554 install -r -g config\Mobile_App_Build\Dev-V8.8.2-R1.apk` (`-r` replaces an installed version, `-g` grants its permissions).

Check the app's package and start screen:

```
adb shell cmd package resolve-activity --brief managemyhealth.co.nz
```

It should show `managemyhealth.co.nz/.MainActivity`.

### 7. Turn off animations (makes runs more stable)

```
adb shell settings put global window_animation_scale 0
adb shell settings put global transition_animation_scale 0
adb shell settings put global animator_duration_scale 0
```

### 8. Check Appium

```
appium driver doctor uiautomator2
```

All required checks should be green.

## Framework configuration

The emulator config is `config/mobile/local_android_Emulator_Mobile_App.properties`:

```
appium:deviceName=Android Emulator
udid=emulator-5554
platformName=Android
platformVersion=14
appPackage=managemyhealth.co.nz
appActivity=managemyhealth.co.nz.MainActivity
automationName=UiAutomator2
autoGrantPermissions=true
noReset=false
```

| Setting | Meaning |
|---|---|
| `udid` | The emulator's id from `adb devices`. Appium uses this device even if a real phone is also connected. |
| `platformVersion` | Must match the emulator image: API 34 = Android 14. |
| `appPackage` / `appActivity` | The MMH app and its start screen (step 6). |
| `noReset=false` | App data is cleared at the start of each session, so every run logs in fresh. |

Do not add number settings such as `avdLaunchTimeout` to this file: the framework passes every value as text and Appium rejects text for number settings. That is why the emulator is started by hand (step 5) instead of by Appium.

No Java code changes are needed: `DriverUtil.getAppiumDriver` drives any Android device through Appium, real or emulated.

## Every run

1. Start the emulator: `emulator -avd MMH_Pixel7_API34 -gpu swiftshader_indirect -no-snapshot-load`
2. Check it is connected: `adb devices` shows `emulator-5554   device`
3. Start Appium in its own window: `appium`
4. Run the Maven goal:

```
clean test -Dapp=Happy_Path_Patient_Mobile_App -Drunner=AndroidMobileCukes -Dexecution_type=webmobile -Dconfig=local_android_Emulator_Mobile_App -Denv=UAT -Dbrowser_name=chrome "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/MobileApp-QAResults.html -Dsysteminfo.AppName=Demo-QA"
```

| Option | Value | Why |
|---|---|---|
| `-Dexecution_type` | `webmobile` | Opens desktop Chrome **and** the emulator: scenarios tagged `@WEB` run in Chrome. |
| `-Dconfig` | `local_android_Emulator_Mobile_App` | The file name in `config/mobile`, without `.properties`. |
| `-Denv` | `UAT`, `PREPROD` or `PROD` | Test data column in sheet `Happy_Path_Patient_Mobile_App` of `config/testdata/testdata.xlsx`. There is no `QA` column. |

5. Reports are written to `reports/Extent-Report/`: `MobileApp-QAResults.html`, `Summary.txt`, `Console.log`. The folder is cleared at the start of every run, so copy any earlier report you want to keep before starting.

## Troubleshooting

| Problem | Fix |
|---|---|
| `where emulator` / `where avdmanager` shows `C:\AppiumSDK\tools\...` | The obsolete 2017 `tools` folder is first in the system PATH and runs old versions that cannot create or start Android 14 emulators. Rename `C:\AppiumSDK\tools` to `tools.old` (done on the OptiPlex 7050 test PC), or remove `C:\AppiumSDK\tools` and `C:\AppiumSDK\tools\bin` from the system PATH (needs admin). |
| `adb devices` shows nothing or `offline` | Wait for the emulator to finish booting; run `adb kill-server` then `adb devices`. |
| `adb devices` shows `unauthorized` | Not usual for emulators; wipe data: `emulator -avd MMH_Pixel7_API34 -wipe-data`. |
| Emulator very slow or will not start | Run `emulator -accel-check`; repeat step 3 if WHPX is not usable. Close other heavy apps. |
| Black emulator window over Remote Desktop | Start it with `-gpu swiftshader_indirect`. |
| Test cannot connect to Appium | Check Appium is running on port 4723; add `-Dremote_ip=127.0.0.1` to the Maven goal. |
| `CAP Fatal Error : File not present or Invalid config file name` | `-Dconfig` must match a file name in `config/mobile` exactly, without `.properties`. |
| App does not open | Check the app is installed and the activity in step 6 matches `appActivity`. |
| Test data values are empty | Use `-Denv=UAT`, `PREPROD` or `PROD`; `QA` has no data. |
| First runs time out on waits | Emulators are slower than phones: let the emulator boot fully, turn off animations (step 7). |
| Attachment / upload steps fail | The emulator's camera and file picker differ from a phone; put a test image on the emulator with `adb push C:\New_Provider_Framework_10\config\Images\MMHtest.jpg /sdcard/Download/`. |
