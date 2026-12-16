Sentinel RCI Android Project

This repository contains a reconstructed Android Studio project based on the supplied app-debug.apk.

WHAT WAS IDENTIFIED

Android package: com.example.sentinelrci
Main activity: MainActivity.kt
Website loaded by the app: https://sentinel-rci.onrender.com
Android components identified: WebView, WebChromeClient, and WebViewClient
Location permissions: Approximate and precise location
Number of DEX files found in the APK: 4

IMPORTANT NOTE ABOUT THE SOURCE CODE

The original Kotlin source code was not directly recovered from the APK. The included MainActivity.kt was recreated using information identified in the APK. It may not be identical to the original source code.

The compiled DEX files and original binary resources from the APK are not included in this repository. Keep a copy of the original APK if you are authorized to retain it.

PROJECT CONTENTS

The app folder contains the Android application files, including the manifest, MainActivity.kt, layout, styles, and app build configuration.

The recovered folder contains the APK inventory.

The root folder contains the Gradle project configuration files.

HOW TO OPEN THE PROJECT

1. Install Android Studio and a compatible Java Development Kit. JDK 17 is recommended.
2. Clone or download this repository.
3. Open Android Studio.
4. Select Open and choose the downloaded project folder.
5. Allow Gradle to sync. Install Android SDK Platform 35 if Android Studio requests it.
6. Run the app on an emulator or Android device.

ABOUT THE APP

The Android application uses a WebView to load the hosted Sentinel website. An internet connection is required. Location access depends on the permissions granted on the Android device.

OPTIONAL APK INSPECTION

You can use JADX to inspect the original APK and its resources.

JADX website: https://github.com/skylot/jadx

You can also use APKTool to inspect Android resources and Smali files.

APKTool website: https://github.com/iBotPeaches/Apktool

FINAL NOTE

This repository is a reconstructed starting point. It is not a complete or verified restoration of the original Android project. Build and test the project in Android Studio before distributing it.
