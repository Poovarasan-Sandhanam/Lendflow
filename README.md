# LendFlow

A simulated personal-lending app for Android, built with Kotlin and Jetpack Compose as a structured
learning project for moving from React Native to native Android.

> **Simulation only.** No real money, credit checks, identity verification or payment processing.
> Use synthetic data only.

## Status

| Phase | Scope | Status |
|---|---|---|
| 0 | Toolchain, project skeleton, theme, navigation, docs | ✅ Done |
| – | Compose UI for all screens, on sample data | ✅ Done |
| – | Embedded React Native demo screen | ✅ Done |
| 1 | Loan calculator (pure Kotlin domain + ViewModel + tests) | Planned |
| 2 | Retrofit + Room, offline-first dashboard | Planned |
| 3 | Hilt dependency injection | Planned |
| 4 | WorkManager background sync | Planned |
| 5 | Loan application state machine, KYC (CameraX) | Planned |
| 6 | Secure session, biometric unlock, repayments | Planned |
| 7 | Performance, CI/CD, release process | Planned |
| 8 | React Native → native migration case study | Planned |

## Toolchain

| Tool | Version |
|---|---|
| JDK (Gradle daemon and toolchain) | 17 (Zulu 17.0.18) |
| Gradle (wrapper) | 9.8.2 |
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 (AGP built-in Kotlin) |
| compileSdk / targetSdk / minSdk | 37 / 36 / 26 |
| Android Studio | 2026.2 |

All library versions live in [`gradle/libs.versions.toml`](gradle/libs.versions.toml). See
[ADR 0002](docs/ADR/0002-toolchain-and-versions.md) for why each was chosen.

## Getting started

Requirements: JDK 17 on `JAVA_HOME`, plus Android SDK Platform 37 and Build Tools 36.0.0 installed.
Android Studio creates `local.properties` (`sdk.dir=...`) automatically. On the command line, create it yourself.

Node 22.13+ is also required, because one demo screen uses React Native ([ADR 0004](docs/ADR/0004-embedded-react-native.md)).
Install its packages before the first Gradle build or Android Studio sync:

```bash
npm install
```

```bash
./gradlew assembleDebug              # build the debug APK
./gradlew installDebug               # install on a running emulator/device
./gradlew lintDebug                  # Android lint
./gradlew connectedDebugAndroidTest  # instrumented UI tests (needs emulator/device)
```

### React Native demo screen

Open it from **Account → React Native demo**. Debug builds load the JavaScript from the Metro dev server:

```bash
npm start                                              # keep running in its own terminal
adb reverse tcp:8081 tcp:8081                          # let the device reach Metro
./gradlew installDebug -PreactNativeArchitectures=arm64-v8a  # one CPU architecture, faster build
```

If the project is on an exFAT drive, builds can fail with "Unable to delete file". Point the build output at an
internal disk in `local.properties`; APKs then land under that folder instead of `app/build`:

```properties
lendflow.buildDir=/Users/you/Library/Caches/lendflow-build
```

Release builds bundle the JavaScript into the APK and don't need Metro.

## Project layout

A single `:app` Gradle module, organised by package (see [ADR 0001](docs/ADR/0001-single-module-feature-packages.md)):

```text
app/src/main/java/com/lendflow/
├── LendFlowApplication.kt
├── MainActivity.kt
├── navigation/            # NavKeys, NavDisplay (Navigation 3), bottom-bar MainShell
├── core/
│   ├── designsystem/      # theme (ink/indigo/mint palette), shared components
│   ├── model/             # UI models + repayment formula
│   ├── data/              # SampleData: synthetic data until Phase 2
│   └── ui/                # money and date formatting, TransactionRow
└── feature/
    ├── onboarding/        # welcome carousel, passcode sign-in
    ├── dashboard/         # Home tab
    ├── loans/             # Loans tab + loan detail
    ├── activity/          # Activity tab (transactions)
    ├── account/           # Account tab (profile, settings, sign out)
    ├── calculator/        # loan calculator
    ├── apply/             # 3-step application + decision
    ├── payment/           # make a payment / overpay
    ├── notifications/
    └── reactnative/       # Activity hosting the React Native demo
```

The React Native side lives at the repo root: `index.js` (entry point), `rn/` (screens), and the
Metro, Babel and CLI config files, which their tools expect to find there.

### Navigation map

```text
Welcome ─▶ Sign in (passcode) ─▶ Main shell  [Home | Loans | Activity | Account]
                                   ├─▶ Loan detail ─▶ Make a payment
                                   ├─▶ Calculator ─▶ Apply (purpose → about you → review → decision)
                                   ├─▶ Make a payment
                                   └─▶ Notifications
```

Signing in and signing out replace the whole back stack. Tabs switch in place inside the shell;
Back from any tab other than Home returns to Home first.

`domain/`, `core/network`, `core/database`, `sync/` and the other packages are added when the phase
that needs them begins, not before.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Learning log](docs/LEARNING_LOG.md)
- [Architecture decision records](docs/ADR/)
