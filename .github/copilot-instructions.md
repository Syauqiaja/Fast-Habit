# Copilot Instructions for Fresh Habit

## Build, test, and lint commands

Run commands from the repository root.

- Build debug APK: `./gradlew :app:assembleDebug`
- Full module build (includes tests): `./gradlew :app:build`
- Lint (default variant): `./gradlew :app:lint`
- Unit tests (all variants): `./gradlew :app:test`
- Unit tests (debug): `./gradlew :app:testDebugUnitTest`
- Single unit test method: `./gradlew :app:testDebugUnitTest --tests "com.uqlab.freshhabit.ExampleUnitTest.addition_isCorrect"`
- Instrumentation tests on connected device/emulator: `./gradlew :app:connectedDebugAndroidTest`
- Single instrumentation test method: `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.uqlab.freshhabit.ExampleInstrumentedTest#useAppContext`
- Clean: `./gradlew :app:clean`

## High-level architecture

- This is a **single-module Android app** (`:app`) configured with **Kotlin DSL Gradle** and a **version catalog** (`gradle/libs.versions.toml`) for plugins/dependencies.
- UI is built with **Jetpack Compose + Material 3**. The app entry point is `MainActivity`, which calls `setContent { FreshHabitTheme { ... } }`.
- Theme setup is split under `app/src/main/java/com/uqlab/freshhabit/ui/theme/`:
  - `Theme.kt` defines `FreshHabitTheme` and dynamic color behavior for Android 12+.
  - `Color.kt` and `Type.kt` define Material color/typography tokens used by the theme.
- Android app metadata and launch wiring live in `AndroidManifest.xml`:
  - launcher activity is `.MainActivity`
  - app/activity theme is `@style/Theme.FreshHabit`
- XML resources in `app/src/main/res/values/` are minimal and mostly app-name/theme scaffolding.

## Key conventions in this repository

- Keep dependency and plugin versions in `gradle/libs.versions.toml`, and consume them with `alias(libs.plugins...)` / `libs...` references in Gradle files.
- Use the project package/namespace convention `com.uqlab.freshhabit` for new Kotlin source and tests.
- Compose screens are expected to be wrapped in `FreshHabitTheme` (not raw `MaterialTheme`) to preserve project theming and dynamic-color behavior.
- Compose UI tests and tooling dependencies are scoped as in `app/build.gradle.kts` (`androidTestImplementation` for test APIs, `debugImplementation` for tooling/manifests).
- The project currently targets Java/Kotlin JVM 11 (`sourceCompatibility`, `targetCompatibility`, and `kotlinOptions.jvmTarget`).
