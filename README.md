# KMP/CMP Hello World

Kotlin Multiplatform + Compose Multiplatform POC

## Architecture

- **common/** — Pure Kotlin Multiplatform module
  - Shared platform abstraction (`expect/actual`)
  - `commonMain`: shared logic
  - `androidMain`: Android-specific implementations
  - `iosMain`: iOS-specific implementations
- **androidApp/** — Android application with Jetpack Compose UI
  - Built with AGP 8.9.0 + Kotlin 2.1.0 + AndroidX Compose

## Requirements

- JDK 21
- Android SDK (Platform 35, Build Tools 35.0.0)
- Xcode 16+ (for iOS builds, macOS required)

## Build

### Android
```bash
./gradlew :androidApp:packageDebugApk
```

### iOS Framework
```bash
./gradlew :common:iosSimulatorArm64Framework
```

## Tech Stack

- **Kotlin**: 2.1.0
- **AGP**: 8.9.0
- **Compose**: AndroidX Compose (BOM 2024.12.01)
- **Gradle**: 8.14
