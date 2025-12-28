plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.shearlocationappwithjetpackcompose"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.shearlocationappwithjetpackcompose"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)


    dependencies {
        // ... other dependencies

        // Compose BOM (Bill of Materials)
        implementation(platform("androidx.compose:compose-bom:2023.08.00")) // Use the latest stable version
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-graphics")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.activity:activity-compose:1.8.2") // Latest stable

        // Google Maps Platform - Places SDK
        implementation("com.google.android.libraries.places:places:3.3.0") // Latest stable
        implementation("com.google.android.libraries.places:places-ktx:2.7.0") // If you want Kotlin extensions

        // Google Maps Platform - Maps Compose Library
        implementation("com.google.maps.android:maps-compose:4.3.1") // Latest stable
        implementation("com.google.maps.android:maps-compose-utils:4.3.1") // For SphericalUtil (or SphericalUtil directly)
        implementation("com.google.maps.android:android-maps-utils:3.1.0") // For SphericalUtil if not using compose-utils

        // Google Location Services
        implementation("com.google.android.gms:play-services-location:21.0.1") // Latest stable

        // Accompanist Permissions (for easier permission handling in Compose)
        implementation("com.google.accompanist:accompanist-permissions:0.34.0") // Latest stable

        // View Binding for the original Java code, but not directly for compose
        // If you plan to mix, keep it. Otherwise, you can remove AutocompleteAddressActivityBinding references.
        // implementation("androidx.databinding:viewbinding:x.y.z") // If you generated it

        // ... other dependencies
    }

}