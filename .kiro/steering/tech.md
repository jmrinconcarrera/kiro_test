# Technology Stack

## Core Technologies

- **Platform**: Android (native)
- **Build System**: Gradle
- **IDE**: Android Studio (IntelliJ-based)
- **Language**: Java/Kotlin (standard Android development)

## Build System & Dependencies

- **Build Tool**: Gradle with Android Gradle Plugin
- **Package Management**: Gradle dependency management
- **Build Outputs**: 
  - APK files for direct installation
  - AAB (Android App Bundle) files for Play Store distribution

## Development Environment

- **Primary IDE**: Android Studio
- **Secondary Support**: VS Code with Kiro integration
- **Version Control**: Git
- **AI Assistant**: Kiro (with MCP currently disabled)

## Common Commands

### Build Commands
```bash
# Build the project
./gradlew build

# Build debug APK
./gradlew assembleDebug

# Build release bundle for Play Store
./gradlew bundleRelease

# Clean build artifacts
./gradlew clean
```

### Testing Commands
```bash
# Run unit tests
./gradlew test

# Run instrumented tests (requires device/emulator)
./gradlew connectedAndroidTest
```

### Installation Commands
```bash
# Install debug build to connected device
./gradlew installDebug

# Uninstall from device
./gradlew uninstallDebug
```

### Utility Commands
```bash
# List all available tasks
./gradlew tasks

# Check dependencies
./gradlew dependencies
```

## Configuration Files

- **google-services.json**: Google Services configuration (excluded from version control)
- **local.properties**: Local SDK paths and configuration
- **Keystore files**: For app signing (excluded from version control)