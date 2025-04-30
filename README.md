# CurvedBottomBar

A customizable curved bottom navigation bar for Android applications.

## Installation

Add the following to your project's `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        // ... other repositories
        maven { url = uri("https://jitpack.io") }
    }
}
```

Add the dependency to your app's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.Pathrinarayanan:CurvedBottomBar:main-SNAPSHOT")
}
```

## Usage

```kotlin
// Add CurvedBottomBar to your layout
<com.pathrin.curvedbottombar.CurvedBottomBar
    android:id="@+id/curvedBottomBar"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom"
    app:backgroundColor="@color/white"
    app:selectedItemColor="@color/primary"
    app:unselectedItemColor="@color/gray" />

// In your Activity/Fragment
val curvedBottomBar = findViewById<CurvedBottomBar>(R.id.curvedBottomBar)
curvedBottomBar.setupWithNavController(navController)
```

## Features

- Customizable curved design
- Smooth animations
- Easy integration with Navigation Component
- Support for icons and labels
- Customizable colors and styles

## License

This project is licensed under the MIT License - see the LICENSE file for details. 