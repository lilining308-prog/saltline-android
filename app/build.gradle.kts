plugins {
    id("com.android.application")
}

android {
    namespace = "com.saltline.game"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.saltline.game"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        create("release") {
            val ks = file("saltline.jks")
            if (ks.exists()) {
                storeFile = ks
                storePassword = "saltline"
                keyAlias = "saltline"
                keyPassword = "saltline"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            val ks = file("saltline.jks")
            signingConfig = if (ks.exists()) signingConfigs.getByName("release") else null
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }
}
