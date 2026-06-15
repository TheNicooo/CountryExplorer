plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.ksp)
    id("dagger.hilt.android.plugin")
}

android {
    namespace = "com.techtest.countryexplorer"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.techtest.countryexplorer"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        val apiKey = libs.versions.googleMapsApiKey.get()
        manifestPlaceholders["mapsApiKey"] = apiKey
        val defaultTechnicalTestToken = "rc_live_demo"
        val apiToken = providers.gradleProperty("COUNTRY_API_TOKEN")
            .getOrElse(defaultTechnicalTestToken)
        buildConfigField("String", "COUNTRY_API_TOKEN", "\"$apiToken\"")
        val databaseName = providers.gradleProperty("DATABASE_NAME")
            .getOrElse("database")
        buildConfigField("String", "DATABASE_NAME", "\"$databaseName\"")

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            optimization {
                enable = false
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
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    //Kotlin
    implementation(libs.androidx.core.ktx)
    //Lifecycle
    implementation(libs.lifecycle.runtime.ktx)
    //DI
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    //Retrofit
    implementation(libs.retrofit)
    implementation(libs.logging.interceptor)
    implementation(libs.retrofit.converter.gson)
    //Room database
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)
    //Compose
    implementation(libs.activity.compose)
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.graphics)
    implementation(libs.compose.ui.tooling)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.constraintlayout)
    debugImplementation(libs.compose.ui.tooling)
    //Animation
    implementation(libs.lottie)
    implementation(libs.animation.graphics)
    //Image
    implementation(libs.coil)
    //Navigation
    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)
    //Navigation3
    implementation(libs.navigation3.runtime)
    implementation(libs.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)
    implementation(libs.kotlinx.serialization.json)
    // Maps
    implementation(libs.maps.compose)
    implementation(libs.maps.play.services)
    //Tests Compose
    debugImplementation(libs.compose.test.manifest)
    androidTestImplementation(libs.test.junit4)
    androidTestImplementation(libs.junit)
    androidTestImplementation(platform(libs.compose.bom))
    //Test
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.androidx.core)
    androidTestImplementation(libs.androidx.core.ktx)
    androidTestImplementation(libs.androidx.archCore.testing)
    //Robolectric
    testImplementation(libs.robolectric.test)
    //Mockito
    testImplementation(libs.mockito.core)
    testImplementation(libs.mockito.kotlin)
    testImplementation(libs.mockito.inline)
    testImplementation(libs.coroutines.test)
}