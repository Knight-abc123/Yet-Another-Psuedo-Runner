plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.knight.pseudorunner"
    compileSdk = 34

    val ksPath = System.getenv("KEYSTORE_FILE")

    defaultConfig {
        applicationId = "com.knight.pseudorunner"
        minSdk = 26
        targetSdk = 34
        versionCode 20= 19        // Bump this literal integer before each release tag
        versionName = "1.0.20"  // Must match your release tag (e.g., v1.0.9)
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    if (!ksPath.isNullOrEmpty() && file(ksPath).exists()) {
        signingConfigs {
            create("release") {
                storeFile = file(ksPath)
                storeType = "PKCS12"
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (!ksPath.isNullOrEmpty() && file(ksPath).exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
}