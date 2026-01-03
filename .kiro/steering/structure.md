# Project Structure

## Current Structure

```
kiro_test/
├── .git/                    # Git repository metadata
├── .kiro/                   # Kiro AI assistant configuration
│   └── steering/            # AI guidance documents
├── .vscode/                 # VS Code editor settings
├── .gitignore               # Git ignore rules
└── README.md                # Project documentation
```

## Expected Android Project Structure

Once development begins, the typical Android project structure will include:

```
kiro_test/
├── app/                     # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/        # Java/Kotlin source code
│   │   │   ├── res/         # Android resources
│   │   │   └── AndroidManifest.xml
│   │   ├── test/            # Unit tests
│   │   └── androidTest/     # Instrumented tests
│   ├── build.gradle         # Module build configuration
│   └── proguard-rules.pro   # ProGuard configuration
├── gradle/                  # Gradle wrapper files
├── build.gradle             # Project build configuration
├── settings.gradle          # Project settings
└── gradlew                  # Gradle wrapper script
```

## Organization Principles

### Source Code Organization
- **Package Structure**: Follow reverse domain naming (com.example.kirotest)
- **Feature-based**: Organize code by features rather than technical layers
- **Separation of Concerns**: Clear separation between UI, business logic, and data layers

### Resource Organization
- **Drawable Resources**: Organize by type and usage (icons, backgrounds, etc.)
- **Layout Files**: Name descriptively (activity_main.xml, fragment_detail.xml)
- **String Resources**: Use meaningful keys and group by feature

### Build Configuration
- **Module-level**: App-specific configuration in app/build.gradle
- **Project-level**: Shared configuration in root build.gradle
- **Dependencies**: Centralize version management where possible

## File Naming Conventions

### Source Files
- **Activities**: `MainActivity.java`, `DetailActivity.java`
- **Fragments**: `HomeFragment.java`, `SettingsFragment.java`
- **Adapters**: `ItemListAdapter.java`
- **Models**: `User.java`, `Product.java`

### Resource Files
- **Layouts**: `activity_main.xml`, `fragment_home.xml`, `item_list.xml`
- **Drawables**: `ic_home.xml`, `bg_button.xml`
- **Colors**: Use semantic naming in `colors.xml`
- **Strings**: Group by feature in `strings.xml`

## Git Workflow

- **Main Branch**: `main` for stable code
- **Feature Branches**: Use descriptive names (`feature/user-authentication`)
- **Commit Messages**: Follow conventional commit format
- **Ignored Files**: Comprehensive .gitignore for Android development artifacts