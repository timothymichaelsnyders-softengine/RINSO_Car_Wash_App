plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.rinso"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.rinso"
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.fragment)
    implementation(libs.recyclerview)
    implementation(files("C:\\Tim\\RINSO car wash app\\rinso_frontendGW\\rinso_frontendGW\\jtds-1.3.1.jar"))
    implementation(libs.cardview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation("mysql:mysql-connector-java:5.1.49")
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
    implementation("com.github.PayHereDevs:payhere-android-sdk:v3.0.17")
}