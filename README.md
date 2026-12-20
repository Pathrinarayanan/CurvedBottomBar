# CurvedBottomBar

[![Android CI](https://github.com/Pathrinarayanan/CurvedBottomBar/actions/workflows/android.yml/badge.svg)](https://github.com/Pathrinarayanan/CurvedBottomBar/actions/workflows/android.yml)
[![JitPack](https://jitpack.io/v/Pathrinarayanan/CurvedBottomBar.svg)](https://jitpack.io/#Pathrinarayanan/CurvedBottomBar)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)
![minSdk](https://img.shields.io/badge/minSdk-24-3DDC84?logo=android&logoColor=white)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

Two ready-made bottom navigation bars for **Jetpack Compose**, drawn with `Canvas` and animated with springs. There are no XML or View dependencies.

| Composable | What it does |
|---|---|
| `CurvedBottomBar` | A bar with a smooth notch cut into the centre (Bézier curves), sized for a floating action button. You put your own items in it. |
| `FloatedNavigationBar` | A rounded bar where a "ball" springs to the selected tab, and the selected icon grows and lifts into it. |

## Install

**1. Add JitPack** to `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```

**2. Add the dependency** to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.Pathrinarayanan:CurvedBottomBar:3.0.0")
}
```

## Usage

### FloatedNavigationBar

```kotlin
import io.github.pathrinarayanan.curvedbottombar.FloatedNavigationBar
import io.github.pathrinarayanan.curvedbottombar.model.NavItem

val items = listOf(
    NavItem(Icons.Default.Home, "Home"),
    NavItem(Icons.Default.Search, "Search"),
    NavItem(Icons.Default.FavoriteBorder, "Saved"),
    NavItem(Icons.Default.Person, "Profile"),
)
var selected by rememberSaveable { mutableIntStateOf(0) }

Scaffold(
    bottomBar = {
        FloatedNavigationBar(
            selectedIndex = selected,
            items = items,
            onItemSelected = { selected = it },
        )
    }
) { padding -> /* screen content */ }
```

| Parameter | Default | Description |
|---|---|---|
| `selectedIndex` | required | Index of the selected tab |
| `items` | required | `List<NavItem>` (icon and label) |
| `onItemSelected` | required | Called with the tapped index |
| `ballColor` | `colorScheme.primary` | Colour of the floating ball |
| `backgroundColor` | `colorScheme.primaryContainer` | Bar colour |
| `indicatorColor` | `primary` at 10% alpha | Pill behind the selected tab |
| `modifier` | `Modifier` | Applied to the bar |

### CurvedBottomBar

```kotlin
import io.github.pathrinarayanan.curvedbottombar.CurvedBottomBar

Box(contentAlignment = Alignment.TopCenter) {
    CurvedBottomBar(
        backgroundColor = MaterialTheme.colorScheme.primaryContainer,
        height = 80.dp,
    ) {
        IconButton(onClick = { }) { Icon(Icons.Default.Home, "Home") }
        IconButton(onClick = { }) { Icon(Icons.Default.Search, "Search") }
        Spacer(Modifier.width(56.dp)) // room for the notch
        IconButton(onClick = { }) { Icon(Icons.Default.Notifications, "Alerts") }
        IconButton(onClick = { }) { Icon(Icons.Default.Person, "Profile") }
    }
    FloatingActionButton(onClick = { }, modifier = Modifier.offset(y = (-24).dp)) {
        Icon(Icons.Default.Add, "Add")
    }
}
```

| Parameter | Default | Description |
|---|---|---|
| `backgroundColor` | `Color.Red` | Bar colour |
| `height` | `80.dp` | Bar height. The notch depth scales with it. |
| `horizontalPadding` | `24.dp` | Padding around the items |
| `content` | empty | A `RowScope` slot for your items, spaced evenly |
| `modifier` | `Modifier` | Applied to the bar |

## How it works

- **The curve:** the notch is two cubic Bézier segments between 35% and 65% of the width, dipping to 70% of the height. Everything is relative, so it fits any screen width and any `height`.
- **The ball:** an `Animatable` x-offset is worked out from `BoxWithConstraints` (`itemWidth × index + itemWidth / 2`) and animated in a `LaunchedEffect(selectedIndex)` with a medium-bouncy spring.
- **The icons:** `animateFloatAsState` drives scale, lift and alpha in a `graphicsLayer`, so the animation doesn't trigger recomposition or layout passes.

## Requirements

- minSdk 24
- Jetpack Compose with Material 3

## Releases

The latest is **3.0.0**, which moves the package to `io.github.pathrinarayanan.curvedbottombar`. See [CHANGELOG.md](CHANGELOG.md) for the one-line import change when upgrading from 2.x.

## Sample app

The `app` module demos both bars. Run it with `./gradlew :app:installDebug`.

## License

[MIT](LICENSE) © Pathri Narayanan
