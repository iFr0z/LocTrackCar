import java.util.Properties

val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")

if (localPropertiesFile.exists()) {
    localProperties.load(localPropertiesFile.reader())
} else {
    throw GradleException("local.properties not found in project root!")
}

val mapkitApiKey = localProperties.getProperty("MAPKIT_API_KEY")
    ?: throw GradleException("MAPKIT_API_KEY not found in local.properties!")

plugins {
    id("com.android.application")
    id("com.google.devtools.ksp")
}

android {
    namespace = "tk.ifroz.loctrackcar"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "tk.ifroz.LocTrackCar"
        minSdk = 26
        targetSdk = 37
        versionCode = 90
        versionName = "10.4.1"
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
            }
        }
    }

    buildTypes.all {
        buildConfigField("String", "MAPKIT_API_KEY", "\"$mapkitApiKey\"")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_24
        targetCompatibility = JavaVersion.VERSION_24
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")

    implementation("com.google.android.material:material:1.14.0")
    implementation("androidx.activity:activity-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.room:room-runtime:2.8.5")
    implementation("androidx.room:room-ktx:2.8.5")
    ksp("androidx.room:room-compiler:2.8.5")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.11.1")
    implementation("androidx.work:work-runtime:2.12.0")
    implementation("androidx.work:work-runtime-ktx:2.12.0")
    implementation("androidx.fragment:fragment-ktx:1.9.2")
    implementation("androidx.navigation:navigation-fragment-ktx:2.10.2")
    implementation("androidx.navigation:navigation-ui-ktx:2.10.2")
    implementation("androidx.constraintlayout:constraintlayout:2.2.2")
    implementation("androidx.core:core-ktx:1.20.0")

    implementation("com.google.android.gms:play-services-location:21.4.0")
    implementation("com.yandex.android:maps.mobile:4.45.0-full")
}