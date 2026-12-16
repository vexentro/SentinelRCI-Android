# Sentinel RCI — Reconstructed Android Project

This repository contains a reconstructed Android Studio project based on the supplied `app-debug.apk`.

## What was identified

- Android package/class identifier: `com.example.sentinelrci.MainActivity`
- Main activity filename recorded in DEX metadata: `MainActivity.kt`
- Embedded website: https://sentinel-rci.onrender.com
- WebView-related identifiers: `WebView`, `WebChromeClient`, and `WebViewClient`
- Location permissions: coarse and fine location
- Four DEX files in the APK

## Important recovery limitation

The original Kotlin source was not directly decompiled. The included `MainActivity.kt` is a clean-room reconstruction based on identifiers and strings found in the APK; it is not claimed to be identical to the original source. The APK's compiled DEX files and binary resources are not included in this GitHub repository. Keep the original APK privately if you are authorized to retain it.

## Project structure

```
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/sentinelrci/MainActivity.kt
│       └── res/
│           ├── layout/activity_main.xml
│           └── values/styles.xml
├── recovered/
│   └── APK-INVENTORY.txt
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Open in Android Studio

1. Install Android Studio and a compatible JDK (17 recommended).
2. Clone or download this repository.
3. In Android Studio, choose **Open** and select the project folder.
4. Allow Gradle sync and install Android SDK Platform 35 if prompted.
5. Run the `app` configuration on an emulator or Android device.

The app is a WebView shell that loads the hosted Sentinel website. Internet access is required. Location prompts depend on Android runtime permission.

## More faithful APK recovery

For a closer recovery, run JADX against your original APK and inspect the decoded resources:

```bash
jadx -d jadx-output app-debug.apk
```

JADX: https://github.com/skylot/jadx

To decode Android resources and Smali:

```bash
apktool d app-debug.apk -o apktool-output
```

APKTool: https://github.com/iBotPeaches/Apktool

## Build note

This repository is a reconstructed starting point, not a verified byte-for-byte restoration of the original Android project. Build and test it in Android Studio before relying on it for distribution.
