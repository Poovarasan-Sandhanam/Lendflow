# ADR 0004: Embed React Native for one demo screen

- **Status:** Proposed (on the `feature/react-native` branch)
- **Date:** 2026-12-28

## Context

LendFlow is a learning project for moving from React Native to native Android, and Phase 8 is a migration
case study. That needs React Native and Compose running side by side in one app.

## Decision

Embed React Native 0.89.1 in `:app`. It runs in its own `ReactNativeActivity`, opened from the Account tab.
All other screens stay in Compose.

## Consequences

- **Separate Activity:** the simplest supported host, but the screen isn't on the Navigation 3 back stack.
- **Node is a build requirement:** the React Native Gradle plugin lives in `node_modules`, so Gradle can't
  configure the project until `npm install` has run.
- **Repository mode:** `FAIL_ON_PROJECT_REPOS` became `PREFER_SETTINGS`, because the plugin adds project
  repositories. Those are still ignored, but the build no longer fails when a plugin adds one.
- **Newer toolchain than React Native's own:** 0.89.1 is built with Gradle 9.4.1, AGP 9.2.1 and Kotlin 2.3.21.
  LendFlow's newer versions work, but recheck them when upgrading or adding React Native libraries.
- **Network access:** `INTERNET` and cleartext HTTP are declared in the debug manifest only, for Metro.
- **exFAT drives:** they have no symlinks, so `.npmrc` turns off npm's bin links and Gradle calls the CLI by path.
