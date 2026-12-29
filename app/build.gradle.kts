import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    id("com.facebook.react")
}

// Optional, per machine: lendflow.buildDir in local.properties moves build output elsewhere.
// Needed when the project is on an exFAT drive, where macOS "._" files break Gradle's cleanup.
val externalBuildDir: File? = rootProject.file("local.properties")
    .takeIf { it.exists() }
    ?.let { file -> Properties().apply { file.inputStream().use(::load) } }
    ?.getProperty("lendflow.buildDir")
    ?.let(::File)

externalBuildDir?.let { layout.buildDirectory.set(it.resolve("app")) }

// The defaults assume the Gradle project sits in an android/ subfolder; here it is the repo root.
react {
    root.set(rootDir)
    reactNativeDir.set(rootDir.resolve("node_modules/react-native"))
    codegenDir.set(rootDir.resolve("node_modules/@react-native/codegen"))
}

android {
    namespace = "com.lendflow"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.lendflow"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    externalBuildDir?.let { dir ->
        externalNativeBuild.cmake.buildStagingDirectory = dir.resolve("cxx")
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)

    // Versions come from node_modules/react-native through the React Native Gradle plugin.
    implementation("com.facebook.react:react-android")
    implementation("com.facebook.react:hermes-android")

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.ext.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
