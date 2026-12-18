plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kover)
}

android {
    namespace = "com.drodobyte.lostpet"
    compileSdk {
        version = release(libs.versions.sdk.compile.get().toInt()) {
            minorApiLevel = libs.versions.sdk.compileMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "com.drodobyte.lostpet"
        minSdk = libs.versions.sdk.min.get().toInt()
        targetSdk = libs.versions.sdk.target.get().toInt()
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        testInstrumentationRunnerArguments["clearPackageData"] = "true"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug") // choose your real keys!
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    flavorDimensions += "api"
    productFlavors {
        create("mock") {
            dimension = "api"
        }
        create("real") {
            dimension = "api"
        }
    }

    buildFeatures {
        compose = true
    }
    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(17)
        }
    }
}

dependencies {
    implementation(libs.hilt)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit)
    androidTestImplementation(libs.androidx.test.runner)

    kover(project(":core:data"))
    kover(project(":feature:pets"))
}

kover {
    reports {
        verify {
            rule {
                minBound(95)
            }
        }
        filters {
            includes {
                classes("*.PetsViewModel", "*.DefaultPetRepository")
            }
        }
    }
}
