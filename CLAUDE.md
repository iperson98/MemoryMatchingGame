# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Memory Matching Game is an Android application built with Kotlin and Jetpack Compose. The project uses a standard Android application structure with Gradle Kotlin DSL for build configuration.

**Package name**: `com.android.example.memorymatchinggame`

**Tech stack**:
- Kotlin 2.0.21
- Jetpack Compose with Material3
- Android Gradle Plugin 8.9.0
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 35 (Android 15)

## Build and Development Commands

### Building the project
```bash
./gradlew build
```

### Running tests
```bash
# Run unit tests
./gradlew test

# Run instrumented tests (requires emulator/device)
./gradlew connectedAndroidTest

# Run a specific test class
./gradlew test --tests ExampleUnitTest
```

### Building APK
```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

### Cleaning build artifacts
```bash
./gradlew clean
```

### Running lint checks
```bash
./gradlew lint
```

## Project Structure

```
app/src/main/java/com/android/example/memorymatchinggame/
├── MainActivity.kt                    # Single Activity entry point
└── ui/theme/                          # Jetpack Compose theming
    ├── Color.kt                       # Color definitions
    ├── Theme.kt                       # Theme configuration with dynamic color support
    └── Type.kt                        # Typography definitions
```

## Architecture Notes

### Single Activity Architecture
The app uses a single `MainActivity` that extends `ComponentActivity`. The UI is built entirely with Jetpack Compose composables.

### Theming System
- Located in `ui/theme/` package
- Supports both light and dark themes
- Implements Material3 design with dynamic color support (Android 12+)
- When `dynamicColor = true` and device runs Android 12+, the app adapts to system color scheme
- Falls back to predefined `DarkColorScheme` and `LightColorScheme` for older Android versions

### Dependency Management
Dependencies are managed using Gradle Version Catalogs (`gradle/libs.versions.toml`). When adding dependencies:
1. Add version to `[versions]` section
2. Add library to `[libraries]` section with version reference
3. Add dependency in `app/build.gradle.kts` using `implementation(libs.dependency.name)`

### Compose UI Pattern
The project follows standard Jetpack Compose patterns:
- Composables are annotated with `@Composable`
- Preview composables use `@Preview` annotation
- UI state is managed through Compose's state management system
- Theme wrapping: All composables should be wrapped in `MemoryMatchingGameTheme { }`

## Java/Kotlin Target
The project targets JVM 11. Ensure compatibility when adding new language features or dependencies.
