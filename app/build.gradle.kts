import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// LEER VARIABLES DE local.properties
val propiedades = Properties()
val archivoLocal = rootProject.file("local.properties")

if (archivoLocal.exists()) {
    archivoLocal.inputStream().use {
        propiedades.load(it)
    }
}

android {
    namespace = "com.example.casino"

    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.casino"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // VARIABLES DE CONEXIÓN SQL SERVER
        buildConfigField("String", "DB_IP", "\"${propiedades.getProperty("DB_IP", "")}\"")
        buildConfigField("String", "DB_PORT", "\"${propiedades.getProperty("DB_PORT", "")}\"")
        buildConfigField("String", "DB_BASE", "\"${propiedades.getProperty("DB_BASE", "")}\"")
        buildConfigField("String", "DB_USER", "\"${propiedades.getProperty("DB_USER", "")}\"")
        buildConfigField("String", "DB_PASSWORD", "\"${propiedades.getProperty("DB_PASSWORD", "")}\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("net.sourceforge.jtds:jtds:1.3.1")
    implementation("androidx.cardview:cardview:1.0.0")
}
