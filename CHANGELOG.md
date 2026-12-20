# Changelog

## 3.0.0
**Breaking:** the package moved from `com.example.curvedbottombar` to `io.github.pathrinarayanan.curvedbottombar`.
Update your imports:

```diff
- import com.example.curvedbottombar.FloatedNavigationBar
- import com.example.curvedbottombar.model.NavItem
+ import io.github.pathrinarayanan.curvedbottombar.FloatedNavigationBar
+ import io.github.pathrinarayanan.curvedbottombar.model.NavItem
```

- The sample app now demos both bars.
- Unit tests for the floating-ball position. An out-of-range `selectedIndex` is now clamped instead of drawing the ball off the bar.
- Build cleanup (a stray import and a hardcoded publish version).

## 2.2.0
- Added `FloatedNavigationBar`, a bar with a spring-animated floating ball.

## 2.0.2
- Publishing fixes for JitPack.

## 1.2.x
- `CurvedBottomBar`, a bottom bar with a Bézier notch for a FAB.
