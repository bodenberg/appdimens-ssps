# AppDimens SSP, HSP, WSP
<img referrerpolicy="no-referrer-when-downgrade" src="https://static.scarf.sh/a.png?x-pxid=c894c661-fc66-4d10-87e3-6bc795e4ca4f" />

![AppDimens Banner](IMAGES/banner_top.png)

**AppDimens** is the most complete responsive typography and dimension library for Android. It provides thousands of pre-calculated `@dimen` resources ready to use — plus dynamic Compose extensions, code-level APIs, conditional builders, orientation-aware inverters, and accessibility-aware variants — all in a single, zero-configuration dependency.

---

## 🛠️ Installation

```kotlin
dependencies {
    implementation("io.github.bodenberg:appdimens-ssps:3.3.0")
}
```

**Requirements:** Min SDK 24 · Compile SDK 36 · Kotlin & Java · XML & Jetpack Compose

---

## 🔀 Which AppDimens Library Should I Use?

AppDimens is a family of libraries — pick the one that matches your project type:

| Your project | Recommended library |
|--------------|---------------------|
| **Jetpack Compose** | [**appdimens-dynamic**](https://github.com/bodenberg/appdimens-dynamic) — dynamic, aspect-ratio and orientation-aware Compose-first scaling |
| **Kotlin Multiplatform (KMP)** | [**appdimens-kmp**](https://github.com/bodenberg/appdimens-kmp) — multiplatform SSP/HSP/WSP scaling |
| **XML, Kotlin/Java code, or hybrid (this library)** | **AppDimens SSPS** — pre-calculated `@dimen` resources + Compose extensions + code-level APIs |

---

## 💻 Usage Examples

### 1. Jetpack Compose

**Basic — Auto-Scaling Extensions:**
```kotlin
import com.appdimens.ssps.compose.ssp
import com.appdimens.ssps.compose.hsp
import com.appdimens.ssps.compose.wsp
import com.appdimens.ssps.compose.sem

Text(
    text = "Smallest Width Scaling",
    fontSize = 16.ssp,      // Scales relative to the device's smallest width
    lineHeight = 20.ssp
)

Text(
    text = "Width Scaling",
    fontSize = 18.wsp       // Scales relative to the device's width
)

Text(
    text = "Height Scaling",
    fontSize = 20.hsp       // Scales relative to the device's height
)

Text(
    text = "Fixed Scale",
    fontSize = 14.sem       // Scales by Smallest Width but IGNORES system font scale
)
```

**Inverter Shortcuts — Orientation-Aware Scaling:**
```kotlin
import com.appdimens.ssps.compose.sspPh
import com.appdimens.ssps.compose.sspLw
import com.appdimens.ssps.compose.hspLw
import com.appdimens.ssps.compose.wspLh

// .sspPh → uses Smallest Width by default; in Portrait → switches to Height
val adaptiveVert = 32.sspPh

// .sspLw → uses Smallest Width by default; in Landscape → switches to Width
val adaptiveHorz = 32.sspLw

// .hspLw → uses Height by default; in Landscape → switches to Width
val heightToWidth = 50.hspLw

// .wspLh → uses Width by default; in Landscape → switches to Height
val widthToHeight = 50.wspLh
```

**Aspect-ratio aware (`sspa`, `hspa`, `wspa`, `sema`, `hema`, `wema`):** Applies an aspect-ratio adjustment on top of the XML-resolved `@dimen` value. Examples: **`16.sspa`**, **`32.hspa`**, **`16.sema`** (Compose) and **`DimenSsp.sspa(ctx, 16)`** (code). The `*ia` aliases (`sspia`, `hemia`, …) match the corresponding `*a` APIs. Factors update when **`(smallestScreenWidthDp, screenWidthDp, screenHeightDp, densityDpi)`** change. Optional prefetch: **`DimenSsp.warmupSspsFactors(context)`**.

**Sample app:** the **`app`** module compares **`ssp` / `hsp` / `wsp` / `sem`** with **`sspa` / `hspa` / `wspa` / `sema`** in Compose (`com.example.app.compose.ExampleActivity`). Buttons on that screen open the Kotlin and Java samples, which use XML layouts and show every value on the device. **`ExampleScreensTest`** opens the three screens on a phone, in landscape and on a tablet, and checks the values. Instrumented coverage: **`AppDimensSspsAspectRatioInstrumentedTest`**.

**Facilitators — Quick Conditional Overrides:**
```kotlin
import com.appdimens.ssps.common.Orientation
import com.appdimens.ssps.compose.AppDimensProvider
import com.appdimens.ssps.compose.sspRotate
import com.appdimens.ssps.compose.sspMode
import com.appdimens.ssps.compose.sspQualifier
import com.appdimens.ssps.compose.sspScreen

// Optional root wrapper — caches UiMode (incl. foldables) for *Mode / *Screen facilitators
setContent { AppDimensProvider { /* app UI */ } }

// Rotate Facilitators:
// 1. Int variant (Scales result by default)
val size1 = 16.sspRotate(24) // 16.ssp default, 24.ssp in Landscape

// 2. TextUnit receiver + Int rotation (Plain receiver: keeps raw TextUnit if not in target orientation;
//    rotation branch still resolves the Int via resources)
val size2 = 16.ssp.sspRotatePlain(24) // 16.ssp default, 24.ssp in Landscape, raw 16.sp otherwise

// 3. TextUnit variant (Follows Int logic)
val size3 = 16.sp.sspRotate(24) // 16.ssp default, 24.ssp in Landscape

// 4. Two pre-resolved TextUnits — no resource lookup; only orientation branch (same for .hsp/.wsp)
val size4 = 30.ssp.sspRotatePlain(20.ssp)
val size5 = 30.ssp.sspRotatePlain(20.ssp, Orientation.LANDSCAPE) // orientation optional; default is LANDSCAPE

// 5. Nested extensions (inner expression runs first)
val size6 = 16.ssp.sspRotatePlain(20.ssp.sspRotatePlain(14.ssp))

// Other Facilitators:
val modeVal = 16.sspMode(40, UiModeType.TELEVISION)
val qualVal = 16.sspQualifier(24, DpQualifier.SMALL_WIDTH, 600)
val scrVal = 16.sspScreen(32, UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600)
```

**Nesting extensions vs. `scaledSp().screen(...)`**

- You can chain facilitator extensions (e.g. nested `sspRotatePlain`). Evaluation order is **inside-out**, i.e. the order of nesting in code.
- For nesting, prefer **`sspRotatePlain` / `hspRotatePlain` / `wspRotatePlain` with two `TextUnit` arguments** so neither operand of that call is passed through another resource resolution step. Alternatively, use the `TextUnit` + `TextUnit` overload so both sides are already the final scaled values you want.
- **`scaledSp().screen(...)`** builds a list of rules sorted by **priority** (and tie-breakers on dp thresholds). The first matching rule wins — this is **not** the same as nested extension order.
- Plain `TextUnit` + `Int` `*RotatePlain` still resolves the **rotation** `Int` via the library; only the **receiver** stays untouched when the orientation does not match.

**DimenSspScaled Builder — Complex Multi-Condition Chains:**
```kotlin
import com.appdimens.ssps.common.Orientation
import com.appdimens.ssps.compose.scaledSp

val dynamicText = 16.scaledSp()
    // Priority 1: TV + sw ≥ 600 → 40.ssp
    .screen(UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600, 40.ssp)
    // Priority 2: Any TV → 32.ssp
    .screen(UiModeType.TELEVISION, customValue = 32.ssp)
    // Priority 3: Landscape → 20.wsp
    .screen(orientation = Orientation.LANDSCAPE, customValue = 20.wsp)
    .ssp // Resolve with Smallest Width adaptation as fallback
```

### 2. XML Layouts

Use dimension resources directly — all values from `1` to `600` are pre-generated:

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">

    <!-- SSP: Scales based on smallest width -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/_16ssp"
        android:text="Smallest Width Scaled" />

    <!-- WSP: Scales based on screen width -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/_16wsp"
        android:text="Width Scaled" />

    <!-- HSP: Scales based on screen height -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/_16hsp"
        android:text="Height Scaled" />
</LinearLayout>
```

### 3. Kotlin (Code Level)

```kotlin
// Core — Pixel values (converted from Sp)
val fontSizePx = DimenSsp.ssp(context, 16)    // Smallest Width
val heightPx   = DimenSsp.hsp(context, 32)    // Height
val widthPx    = DimenSsp.wsp(context, 100)   // Width

// Accessibility — Ignore font scaling
val fixedSpPx  = DimenSsp.sem(context, 16)    // Without font scaling

// Aspect ratio — same XML bucket, extra geometry multiplier (+ optional warmup)
DimenSsp.warmupSspsFactors(context)
val sspPx      = DimenSsp.ssp(context, 32)
val sspaPx     = DimenSsp.sspa(context, 32)

// Kotlin Extensions
import com.appdimens.ssps.code.ssp
import com.appdimens.ssps.code.hsp
import com.appdimens.ssps.code.scaledSp

val size = 16.ssp(context)
val adaptiveFont = 16.hsp(context)
val withAr = 32.sspa(context)

// DimenSspScaled builder
val builderSp = 16.scaledSp()
    .screen(UiModeType.TELEVISION, 40)
    .ssp(context)

// Resource IDs
val resId = DimenSsp.sspRes(context, 16)

// Inverter shortcuts
val adaptive = DimenSsp.hspLw(context, 20)    // Height → Width in Landscape

// Facilitators
val rotated = DimenSsp.sspRotate(context, 16, Orientation.LANDSCAPE)
val modeVal = DimenSsp.sspMode(context, 16, 32, UiModeType.TELEVISION)
```

### 4. Java (Code Level)

```java
// Core
float fontSizePx = DimenSsp.ssp(context, 16);
int resId = DimenSsp.sspRes(context, 16);

// Accessibility
float fixedSpPx = DimenSsp.sem(context, 16);

// Aspect ratio (optional warmup + compare with base axis)
DimenSsp.warmupSspsFactors(context);
float sspPx = DimenSsp.ssp(context, 32);
float sspaPx = DimenSsp.sspa(context, 32);

// Inverter shortcuts
float adaptive = DimenSsp.hspLw(context, 20);

// DimenSspScaled builder (uses @JvmStatic + @JvmOverloads)
DimenSspScaled scaled = DimenSsp.scaled(16)
    .screen(UiModeType.TELEVISION, 32)
    .screen(DpQualifier.SMALL_WIDTH, 600, 24);

float result = scaled.ssp(context);
```

<br/>
<p align="center">
  <img src="IMAGES/screenshot.png" alt="Layout example" width="25%" />
</p>
<br/>

---

## ✨ What's New in Version 3.3.0

| Feature | Description |
|---------|-------------|
| **Font scale applied once** | Some text sizes multiplied the font scale of the user twice, so large text came out too large. If you corrected this in your app, remove the correction |
| **Example app** | Kotlin and Java screens for every feature |

---

## ✨ What's New in Version 3.2.0

| Feature | Description |
|---------|-------------|
| **Compose version compatibility** | Compose is now `compileOnly` — the library no longer pins a Compose version, so it works with any Compose BOM the app chooses and removes `class/function not found` errors |
| **Triple Axis Scaling** | Full support for SSP (Smallest Width), HSP (Height), and WSP (Width) |
| **Aspect ratio (`*a` variants)** | `sspa`, `hspa`, `wspa`, `sema`, `hema`, `wema` (+ inverters): aspect-ratio adjustment on top of XML-resolved sizes; optional **`DimenSsp.warmupSspsFactors`**. |
| **Accessibility Control** | SEM, HEM, WEM variants to ignore system font scale when necessary |
| **Code-Level API** | Full `DimenSsp` object for Java & Kotlin — resolve text sizes outside of XML and Compose |
| **Inverter Shortcuts** | `.sspPh`, `.sspLw`, `.hspPw`, `.wspLh`, etc. — orientation-aware switching |
| **Facilitators** | `sspRotate`, `sspMode`, `sspQualifier`, `sspScreen` — quick conditional overrides |
| **Advanced Builders** | `DimenSspScaled` for complex chaining with `UiModeType` and `DpQualifier` |
| **Foldable Detection** | `FoldingFeature` integration — detects Fold/Flip open/half-open states |
| **UiModeType** | `NORMAL`, `TELEVISION`, `CAR`, `WATCH`, `FOLD_OPEN`, `FOLD_HALF`, `FLIP_OPEN`, `FLIP_HALF` |

---

## 🧮 Why Pre-Calculated Scales?

Most responsive Android solutions use runtime calculations to convert dimensions — multiplying density, screen metrics, or ratios on every frame or measure pass. **AppDimens takes a fundamentally different approach:**

### The Problem with Runtime Calculations

```kotlin
// ❌ Runtime calculation approach (common in other libraries)
fun scaledSp(value: Int): Float {
    val screenWidth = resources.displayMetrics.widthPixels
    val baseWidth = 360f // arbitrary "design" base
    return value * (screenWidth / baseWidth) // calculated EVERY call
}
```

This has several issues:
- **CPU Cost** — calculated on every call, wasted cycles
- **Mixed units** — `widthPixels` is in pixels and the base is in dp, so the result also depends on the screen density
- **No Qualifier Awareness** — ignores Android's built-in resource qualifier system (`values-sw600dp`, etc.)

### The AppDimens Solution: Pre-Calculated + Qualifier-Aware

AppDimens provides **thousands of `@dimen` resources** calculated ahead of time, one set for each qualifier step:

```
res/
├── values/           → Reference: a 300dp-wide window, `_16ssp` = 16
├── values-sw360dp/   → Phones, `_16ssp` = 19.2
├── values-sw600dp/   → 7" tablets, `_16ssp` = 32
├── values-sw720dp/   → 10" tablets, `_16ssp` = 38.4
├── values-sw1080dp/  → TVs and large screens, `_16ssp` = 57.6
├── values-hNdp/      → The same steps for the window height (`_16hsp`)
├── values-wNdp/      → The same steps for the window width (`_16wsp`)
└── ...               → 358 directories for each of sw, h and w
```

Each value is `token × N / 300`, where `N` is the size in the directory name: the same linear formula as `sdp` in every AppDimens library. The steps are at most 15dp apart, and Android picks the largest one that is not greater than the window, so a value is never larger than the exact result and stays within one step of it.

For curves that grow more slowly on large screens (auto, power, logarithmic, fluid and others), use [`appdimens-dynamic`](https://github.com/bodenberg/appdimens-dynamic).

---

## ⚡ Performance

### XML
The values are calculated before the build. At runtime Android only selects the resource for the window, at the same cost as any other `@dimen`.

### Compose: Near-Zero Cost
The `.ssp`, `.hsp`, `.wsp` extensions use:
- `LocalConfiguration.current` — cached by Compose
- `LocalContext.current.resources.getIdentifier()` — native lookup
- `dimensionResource()` — standard Compose resolution

No extra state or unnecessary recompositions.

---

## 📖 How It Works

### Three Scaling Axes

| Qualifier | Extension | Resource | Based On |
|-----------|-----------|----------|----------|
| **SSP** | `.ssp` | `@dimen/_16ssp` | `smallestScreenWidthDp` — independent of orientation |
| **HSP** | `.hsp` | `@dimen/_16hsp` | `screenHeightDp` — current screen height |
| **WSP** | `.wsp` | `@dimen/_16wsp` | `screenWidthDp` — current screen width |

**Aspect ratio variants** reuse the **same `@dimen/_Nssp` / `_Nhsp` / `_Nwsp`** resources but apply an extra **per-axis multiplier** derived from `_1ssp` / `_1wsp` / `_1hsp` and the current **`(smallestScreenWidthDp, screenWidthDp, screenHeightDp, densityDpi)`** (Compose: **`.sspa`**, **`.hspa`**, **`.wspa`**; SEM-style: **`sema`**, **`hema`**, **`wema`**; inverter forms such as **`sspPh` → `sspPha`**). Near the reference **~1.78** display ratio, base and **`*a`** sizes can coincide; diverging ratios show a clearer delta.

### Resource Naming Convention

```
_{value}{qualifier}

Examples:
  _16ssp      →  16sp scaled by Smallest Width
  _20wsp      →  20sp scaled by Width
  _20hsp      →  20sp scaled by Height
```

Range: **1 to 600** for all qualifiers.

---

## 🏆 Why AppDimens is More Complete

| Feature | AppDimens SSPS | intuit-ssp |
|---------|----------------|------------|
| SSP (Smallest Width) | ✅ | ✅ |
| HSP (Height) | ✅ | ❌ |
| WSP (Width) | ✅ | ❌ |
| SEM, HEM, WEM (Ignore font scale) | ✅ | ❌ |
| Compose extensions | ✅ `.ssp`, `.hsp`, `.wsp` + aspect **`.sspa`**, **`.hspa`**, **`.wspa`**, **`sema`**, … | ❌ |
| Aspect ratio (`*a`) + `warmupSspsFactors` | ✅ | ❌ |
| Code-level API | ✅ `DimenSsp` object | ❌ |
| Conditional builder | ✅ `DimenSspScaled` | ❌ |
| Folding support | ✅ Fold/Flip states | ❌ |
| Range | 1 to 600 | 1 to 600 |

---

## 🚀 Advantages

1. **Zero Configuration** — Works out of the box. No initialization.
2. **Typography Precision** — Triple axis scaling (SSP+HSP+WSP) for perfect layouts.
3. **Hybrid Integration** — Works identically in XML, Compose, and Kotlin/Java code.
4. **Device-Aware** — Built-in detection for TV, Car, Watch, and Foldables.
5. **Accessibility Friendly** — Choose between standard `.ssp` or restricted `.sem`.
6. **Low Runtime Cost** — Values are calculated before the build and looked up by Android's native resource system.

![Extra demonstration](IMAGES/image.png)

> [!IMPORTANT]
> **Recommended Distribution:** It is highly recommended to generate and distribute your application as an **AAB (Android App Bundle)**. This allows the Android system to deliver only the resource qualifiers (like `values-sw600dp`) that match the specific device downloading the app, significantly reducing the final APK size.

---

*Created with the best traditions of responsive and accessible typography for the Android ecosystem.*

<!-- appdimens-family:begin (maintained in bodenberg/appdimens tools/family_block.py) -->
## 🌍 AppDimens family

Same token names and the same math on every platform — [hub](https://github.com/bodenberg/appdimens) · [AI agent skills](https://github.com/bodenberg/appdimens-skills) · [custom strategies](https://github.com/bodenberg/appdimens/blob/main/DOCS/CUSTOM.md) (one JSON for every platform).

| Platform | Library | Scaled `16` |
|---|---|---|
| Android — Jetpack Compose, Views, Java | [appdimens-dynamic](https://github.com/bodenberg/appdimens-dynamic) | `16.sdp` · `16.sdp(context)` |
| Android — XML resources | [appdimens-sdps](https://github.com/bodenberg/appdimens-sdps) | `@dimen/_16sdp` |
| Android — XML text sizes | **appdimens-ssps** (this repository) | `@dimen/_16ssp` |
| Kotlin / Compose Multiplatform | [appdimens-kmp](https://github.com/bodenberg/appdimens-kmp) | `16.sdp` |
| iOS · macOS — SwiftUI, UIKit, AppKit, Metal | [appdimens-ios](https://github.com/bodenberg/appdimens-ios) | `16.sdp` |
| Flutter | [appdimens-flutter](https://github.com/bodenberg/appdimens-flutter) | `16.sdp` |
| React Native / Expo | [appdimens-react-native](https://github.com/bodenberg/appdimens-react-native) | `sdp(16)` |
| Web — HTML/CSS, React, Vue, Svelte, Angular | [appdimens-web](https://github.com/bodenberg/appdimens-web) | `sdp(16)` · `16sdp` |
| .NET — MAUI, WPF, WinForms, WinUI, Android | [appdimens-net-binding](https://github.com/bodenberg/appdimens-net-binding) | `16.Sdp()` · `{sdp:16}` |
| Qt 5/6 — QML, Widgets | [appdimens-qt](https://github.com/bodenberg/appdimens-qt) | `AppDimens.sdp(16)` · `16_sdp` |
| GTK 3/4 and portable C99 | [appdimens-gtk](https://github.com/bodenberg/appdimens-gtk) | `16sdp` (CSS) · `ad_sdp(&m, 16)` |
| LVGL 8/9 — MCUs, embedded Linux | [appdimens-lvgl](https://github.com/bodenberg/appdimens-lvgl) | `lv_ad_sdp(16)` |
| Roku — BrightScript / SceneGraph | [appdimens-roku](https://github.com/bodenberg/appdimens-roku) | `sdp(16)` · `ad.sdp(16)` |
| Python — Tkinter, Qt, Kivy, pygame, Blender | [appdimens-py](https://github.com/bodenberg/appdimens-py) | `ad.sdp(16)` |
| PHP — Laravel, Symfony, WordPress | [appdimens-php](https://github.com/bodenberg/appdimens-php) | `$d->sdp(16)` · `16sdp` |
| Rust — egui, iced, Slint, Bevy, embedded | [appdimens-rust](https://github.com/bodenberg/appdimens-rust) | `d.sdp(16.0)` |
| HarmonyOS — ArkTS, ArkUI | [appdimens-harmonyos](https://github.com/bodenberg/appdimens-harmonyos) | `sdp(16)` |
| Go — Fyne, Gio, Ebitengine | [appdimens-go](https://github.com/bodenberg/appdimens-go) | `d.Sdp(16)` |
| Games — Unity, Unreal, Godot, C/C++, .NET, Android | [appdimens-games](https://github.com/bodenberg/appdimens-games) | `64f.ASdp()` · `AppDimens.asdp(64)` · `appdimens::asdp(64)` |

<!-- appdimens-family:end -->
