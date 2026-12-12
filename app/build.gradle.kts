plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.rustudio.bridge"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rustudio.bridge"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}
