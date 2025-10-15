plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.ejemplo.hooks"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ejemplo.hooks"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
        implementation("androidx.core:core-ktx:1.13.1")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.2")

        // --- DEPENDENCIAS DE JETPACK COMPOSE ---
        // BOM para manejar versiones
        implementation(platform("androidx.compose:compose-bom:2024.04.00"))

        // Integración de Compose en la Activity (para setContent)
        implementation("androidx.activity:activity-compose:1.9.0")

        // UI y Material Design (Text, Button, Column, etc.)
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.material3:material3")

        // Necesario para rememberSaveable (Activity 2.03)
        implementation("androidx.compose.runtime:runtime-saveable")

        // Dependencias de Views tradicionales para Actividades 2.02 y 3.01
        // Si usa un proyecto de Compose, podría necesitar estas:
        // implementation("androidx.appcompat:appcompat:1.6.1")
        // implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    }

