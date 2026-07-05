plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.govefficientapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.govefficientapp"
        minSdk = 29
        targetSdk = 35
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
    buildToolsVersion = "35.0.0"
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.play.services.maps)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation(libs.gson)
    implementation(libs.android.sdk)
    implementation(libs.mapbox.sdk.geojson)
    implementation(libs.android.sdk.v950)
    implementation(libs.swiperefreshlayout)
    implementation("org.maplibre.gl:android-sdk:11.8.2")
    implementation ("com.github.PhilJay:MPAndroidChart:v3.1.0")
    implementation ("org.maplibre.gl:android-sdk:9.5.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation ("com.github.PhilJay:MPAndroidChart:v3.1.0")
    implementation("com.squareup.okhttp3:mockwebserver:4.12.0")


}