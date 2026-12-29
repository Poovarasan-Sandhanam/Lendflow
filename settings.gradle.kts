pluginManagement {
    // React Native ships its Gradle plugin inside node_modules: run `npm install` before Gradle.
    includeBuild("node_modules/@react-native/gradle-plugin")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("com.facebook.react.settings")
}

extensions.configure<com.facebook.react.ReactSettingsExtension> {
    // Calls the CLI directly instead of through npx, which needs node_modules/.bin (see .npmrc).
    autolinkLibrariesFromCommand(
        command = listOf("node", "node_modules/@react-native-community/cli/build/bin.js", "config"),
        workingDirectory = rootDir,
        lockFiles = files("package-lock.json", "package.json", "react-native.config.js"),
    )
}

dependencyResolutionManagement {
    // Not FAIL_ON_PROJECT_REPOS: React Native's plugin adds project repositories. They are ignored.
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "LendFlow"
include(":app")
