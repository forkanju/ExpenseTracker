plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.forkan.expensetracker"

    compileSdk = 36

    defaultConfig {
        applicationId = "com.forkan.expensetracker"
        minSdk = 24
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


    buildFeatures {
        compose = true
    }

    // Optional but good practice for predictable unit tests
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

dependencies {
    // ---------- AndroidX Core ----------
    implementation(libs.androidx.core.ktx)

    // ---------- Lifecycle / MVVM ----------
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // ---------- Compose host + Navigation ----------
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)

    // ---------- Compose UI (BOM-managed) ----------
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.bundles.compose)

    // ---------- Coroutines ----------
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)

    // ---------- DI (Koin) ----------
    implementation(libs.bundles.koin)

    // ---------- Network (Ktor + Serialization) ----------
    implementation(libs.bundles.ktor)
    implementation(libs.kotlinx.serialization.json)

    // ---------- Offline-first DB (Room + KSP) ----------
    implementation(libs.bundles.room)

    // ---------- Unit Tests ----------
    testImplementation(libs.junit4)
    testImplementation(libs.mockk)
    testImplementation(libs.turbine)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.room.testing)

    // ---------- Android / Instrumented Tests ----------
    androidTestImplementation(libs.androidx.test.core.ktx)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Compose UI tests (BOM-managed)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    // ---------- Debug-only ----------
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
