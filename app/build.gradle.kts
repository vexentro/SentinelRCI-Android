plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.sentinelrci"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.sentinelrci"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-reconstructed"
    }

    buildFeatures { viewBinding = false }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.10.0")
}
