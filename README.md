# Mobile Accessibility Workshop — Accessible vs Inaccessible

A hands-on teaching app, built **twice** — once in **SwiftUI (iOS)** and once in
**Jetpack Compose (Android)** — for running workshops on mobile accessibility.

Every topic is a common UI component shown three ways:

| View | What it shows |
|------|---------------|
| **Inaccessible** | A live, deliberately broken version you can poke at with a screen reader |
| **Accessible** | The same UI done right |
| **Why & how** | Who it affects, what's wrong, what to fix, and the platform code side-by-side |

The point is *felt* contrast: turn on **VoiceOver** (iOS) or **TalkBack**
(Android), swipe through the broken version, then the fixed one, and hear the
difference. There are **no real images, videos, or network calls** — system
icons and placeholder text stand in so the focus stays on the accessibility
patterns themselves.

---

## The two apps

| | iOS | Android |
|---|-----|---------|
| **UI toolkit** | SwiftUI | Jetpack Compose (Material 3) |
| **Language** | Swift 6 (strict concurrency) | Kotlin 2.0 |
| **Min / target** | iOS 26 | minSdk 24 · target 36 |
| **Screen reader** | VoiceOver | TalkBack |
| **Folder** | [`iOS/`](iOS/) | [`android/`](android/) |
| **Topics** | 26 examples | 25 demos |

Both apps share the same shape: a home list of topics → a per-topic screen with
the three views above. The wording and structure are intentionally parallel so
the same workshop script works on either platform.

---

## Topics covered

The two apps grew independently, so coverage isn't identical yet. This table is
the catalogue **and** the parity map (see [Parity](#parity) below).

| Topic | What it teaches | iOS | Android |
|-------|-----------------|:---:|:------:|
| Form (labels, checkbox, submit, errors) | Real labels and controls beat placeholders and tappable images | ✓ | ✓ |
| Icon-only buttons | An icon button needs a label that names the *action* | ✓ | ✓ |
| Custom control (no role) | Styled, tappable text has no role/state until you add one | ✓ | ✓ |
| Links in text | Real, focusable inline links vs coloured text | ✓ | ✓ |
| Media list ("tap to play") | Unique labels + a button role, not the same phrase ×N | ✓ | ✓ |
| Informative images | Meaningful images need a real description; `null` only hides decoration | ✓ | ✓ |
| Decorative images | Hide pure decoration so the screen reader isn't cluttered | ✓ | ✓ |
| Slider | A native, adjustable slider vs a drag-only custom one | ✓ | ✓ |
| Custom slider, done right | A hand-built slider *can* be made adjustable | ✓ | ✓ |
| Toggle / switch | Announce on/off state, make the whole row one control | ✓ | ✓ |
| Radio button group | Group role + selected state + "1 of 3" position | ✓ | ✓ |
| Tabs (selectable) | A real tab role + selected state, not coloured text | ✓ | ✓ |
| Disabled controls | Expose "disabled", don't just dim with opacity | ✓ | ✓ |
| Live region / announcements | Announce status changes without moving focus | ✓ | ✓ |
| Headings | Mark headings so the heading-navigation gesture works | ✓ | ✓ |
| Grouping a card | Merge related text into one stop, not four | ✓ | ✓ |
| Tap target size | Meet the minimum target size (WCAG 2.5.8 / 48dp) | ✓ | ✓ |
| Keyboard & focus order | IME action + focus flow through a form | ✓ | ✓ |
| Back / dismiss escape action | A labelled back control + an escape action | ✓ | — |
| Colour-only status | Never encode meaning in colour alone (WCAG 1.4.1) | ✓ | ✓ |
| Colour contrast | Meet the contrast minimums (WCAG 1.4.3) | ✓ | ✓ |
| Dynamic Type / font scaling | Respect the user's text size; don't clip at large sizes | ✓ | ✓ |
| Reduce Motion | Honour the reduce-motion setting | ✓ | ✓ |
| Gesture-only actions | Always pair a hidden gesture with a visible control | ✓ | ✓ |
| Media captions | Sound-only media excludes Deaf / hard-of-hearing users | ✓ | ✓ |
| Flashing content | Avoid more than three flashes per second (WCAG 2.3.1) | ✓ | ✓ |

### Parity

Coverage matches on both platforms but for one iOS-only topic — the **back /
dismiss escape action**. iOS needs it: VoiceOver's two-finger "scrub" triggers
an escape action, and the navigation-bar back button can be hidden. Android's
system Back button/gesture is always present and TalkBack has no equivalent
escape gesture, so the demo doesn't carry its weight there.

A few of the Android topics are also shaped by the platform and lean on safe
stand-ins rather than the real thing:

- **Media captions** and **flashing content** are explanation-led — the app
  ships no real media, and a live >3 Hz flash is a seizure risk, so they teach
  the principle with a text caption strip and a slow, low-contrast pulse.
- **Reduce Motion** reads `Settings.Global.ANIMATOR_DURATION_SCALE` (Android has
  no Compose `LocalReduceMotion`), and **Colour contrast** is a static
  adequate-vs-inadequate comparison (no first-class "increase contrast" API).

---

## Running it

### iOS (`iOS/`)

Requires **Xcode** with the **iOS 26 SDK**.

1. Open `iOS/AccessibilityWorkshop.xcodeproj` in Xcode.
2. Select the **AccessibilityWorkshop** scheme and a simulator or device.
3. Run.

The Xcode project is generated from [`iOS/project.yml`](iOS/project.yml) with
[XcodeGen](https://github.com/yonaskolb/XcodeGen); after editing `project.yml`,
regenerate it with `xcodegen generate` from inside `iOS/`.

### Android (`android/`)

Requires **Android Studio** (Ladybug / 2024.2 or newer).

1. Open the `android/` folder in Android Studio and let it sync Gradle.
2. Run the `app` configuration on a device or emulator (minSdk 24).

Or build and install from a terminal (Windows) without Android Studio:

```powershell
cd android
pwsh -ExecutionPolicy Bypass -File .\build-and-install.ps1
```

See [`android/CLAUDE.md`](android/CLAUDE.md) for the toolchain paths the script
uses and how to adjust them. (The Gradle wrapper jar and `gradlew` scripts are
not committed; Android Studio uses its own bundled Gradle.)

---

## Testing with a screen reader

The whole app is built to be *experienced* with a screen reader on.

**VoiceOver (iOS)** — Settings ▸ Accessibility ▸ VoiceOver, or triple-click the
side button to toggle.

| Gesture | Action |
|---------|--------|
| Swipe right / left | Next / previous element |
| Double-tap | Activate the focused element |
| Two-finger "Z" scrub | Back / escape |
| Two-finger rotate | Rotor (Headings, Links, …) |

**TalkBack (Android)** — Settings ▸ Accessibility ▸ TalkBack, or hold both
volume keys to toggle.

| Gesture | Action |
|---------|--------|
| Swipe right / left | Next / previous element |
| Double-tap | Activate the focused element |
| Swipe up then down | Change the reading control (Headings, Links, Controls…) |
| Swipe up / down | Move by the current reading control, or adjust a slider |

---

## Repository layout

```
a11y-workshop-mobile/
├── README.md            # you are here
├── iOS/                 # SwiftUI app (XcodeGen project.yml + Sources/)
│   ├── project.yml
│   └── Sources/
│       ├── Model/       # AXExample, Explanation, Audience, Route
│       ├── Views/       # ContentView, DemoScreen, ExplanationView, …
│       └── Examples/    # one file per example
└── android/             # Jetpack Compose app
    ├── README.md        # Android-specific workshop notes + cheat-sheet
    ├── CLAUDE.md        # Android build/toolchain notes
    └── app/src/main/java/com/example/a11yworkshop/
        ├── Demo.kt      # Demo/Explanation model + the demos registry
        └── ui/
            ├── HomeScreen.kt
            ├── DemoScreen.kt    # the Inaccessible / Accessible / Why tabs
            ├── components/      # banners, code block, bullet lists
            └── demos/           # one file per topic
```

### Adding a topic

- **iOS:** add a case to `AXExample` (title, subtitle, `affects`, `explanation`)
  in `iOS/Sources/Model/`, then handle it in `AccessibleDemo` /
  `InaccessibleDemo` and add the demo body under `iOS/Sources/Examples/`.
- **Android:** add `ui/demos/MyDemo.kt` exposing `val myDemo = Demo(...)`, then
  import it and append it to the `demos` list in `Demo.kt` (list order = home
  order). See `android/CLAUDE.md` for Compose accessibility gotchas.
