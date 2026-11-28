plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "io.github.czruayna.asistente.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "io.github.czruayna.asistente"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "inicial"
    }
    buildFeatures {
        compose = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    lint {
        abortOnError = true
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":nucleo"))
    implementation(libs.compose.ui)
}
