plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.arplacementapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.arplacementapp"
        minSdk = 24
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity:1.9.0")
    implementation("com.gorisse.thomas.sceneform:sceneform:1.21.0")


    // ARCore from Google
    implementation("com.google.ar:core:1.41.0")

    // Sceneform Maintained by Thomas Gorisse
    implementation("com.gorisse.thomas.sceneform:sceneform:1.21.0")

    // (Optional but recommended)
    implementation("com.gorisse.thomas.sceneform:assets:1.21.0")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}


//dependencyResolutionManagement {
//    repositories {
//        google()
//        mavenCentral()
////        maven { url 'https://jitpack.io' } // Needed for some AR libraries like Sceneform
//    }
//}
