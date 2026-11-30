import java.io.FileInputStream
import java.util.Properties

plugins {
    id("com.android.application")
    // START: FlutterFire Configuration
    id("com.google.gms.google-services")
    // END: FlutterFire Configuration
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.workflowapp.workflow"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.workflowapp.workflow"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    // İmza anahtarı: android/key.properties dosyası varsa release APK onunla imzalanır.
    // Bu dosya ve anahtar (.jks) git'e GİRMEZ (android/.gitignore). Anahtar kaybolursa
    // telefonlara güncelleme kurulamaz; mutlaka yedeklenmeli.
    val anahtarDosyasi = rootProject.file("key.properties")
    val anahtar = Properties()
    if (anahtarDosyasi.exists()) {
        anahtar.load(FileInputStream(anahtarDosyasi))
    }

    signingConfigs {
        create("release") {
            if (anahtarDosyasi.exists()) {
                keyAlias = anahtar["keyAlias"] as String
                keyPassword = anahtar["keyPassword"] as String
                storeFile = file(anahtar["storeFile"] as String)
                storePassword = anahtar["storePassword"] as String
            }
        }
    }

    buildTypes {
        release {
            // Anahtar dosyası yoksa (ör. başka bilgisayar) debug anahtarıyla imzalanır.
            signingConfig = if (anahtarDosyasi.exists()) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
        }
    }
}

// Kotlin 2.4 ile eski "kotlinOptions { jvmTarget = ... }" yazımı kaldırıldı; yeni yazım bu.
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

flutter {
    source = "../.."
}
