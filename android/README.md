# Accessible vs Inaccessible — Jetpack Compose Workshop

A hands-on Android app for a workshop on mobile accessibility. The home screen
lists common UI components. Tap any one and you get **three tabs**:

| Tab | What it shows |
|-----|---------------|
| **Inaccessible** | A live, broken version you can poke at with TalkBack |
| **Accessible** | The same UI done right |
| **Why** | How to test it, what's wrong, what to fix, and the Kotlin code side-by-side |

Everything is Kotlin + Jetpack Compose (Material 3). No real images, videos, or
network calls — system icons stand in so the focus stays on the accessibility
patterns.

---

## Running it

You need **Android Studio** (Ladybug / 2024.2 or newer). The Android SDK is
already detected on this machine.

1. Open Android Studio → **Open** → select this `android/` folder.
2. Let it sync Gradle (it will download Gradle and the dependencies).
3. Run the `app` configuration on a device or emulator (min SDK 24).

**Terminal one-liner** (Windows, no Android Studio needed — uses the locally
discovered JDK/Gradle/SDK, builds, installs, and launches on a connected phone):
```powershell
pwsh -ExecutionPolicy Bypass -File .\build-and-install.ps1
```
See **CLAUDE.md** for the toolchain paths it uses and how to adjust them.

> **Note:** the binary `gradle/wrapper/gradle-wrapper.jar` and the `gradlew`
> scripts are **not** included (they're binaries). Android Studio doesn't need
> them — it uses its own bundled Gradle. If you want the command-line wrapper,
> run the **`wrapper`** Gradle task once from Android Studio (or
> `gradle wrapper` if you have Gradle installed) and it will generate them.

### Toolchain
- AGP 8.7.3 · Kotlin 2.0.21 · Compose BOM 2024.12.01 (Compose 1.7.6)
- compileSdk / targetSdk 35 · minSdk 24 · JDK 17

---

## Turning on TalkBack (do this before the workshop)

TalkBack is Android's screen reader and the single best way to feel these bugs.

- **Enable:** Settings → Accessibility → TalkBack → On. (Or set up the
  *accessibility shortcut* — hold both volume keys — to toggle it fast.)
- On an **emulator**, install TalkBack via Play Store image, or use
  *Settings → Accessibility*. Physical devices are far nicer for a workshop.

### The gestures you'll use most
| Gesture | Action |
|---------|--------|
| Swipe **right / left** | Move to next / previous element |
| **Double-tap** (anywhere) | Activate the focused element |
| Swipe **up then down** (or down then up) | Change the *reading control* (Headings, Links, Controls…) |
| Swipe **up / down** | Move by the current reading control, or adjust a slider |
| Two-finger swipe | Scroll |

**Demo script for each screen:** open the **Inaccessible** tab, swipe through it
with TalkBack and narrate what you hear (or don't). Switch to the **Accessible**
tab and swipe through again. Then open **Why** for the code.

---

## The demos

| # | Topic | The lesson in one line |
|---|-------|------------------------|
| 1 | **Form** | Real `label`, `Role.Checkbox` via `toggleable`, a real `Button`, and announced errors. |
| 2 | **Keyboard & focus order** | `imeAction = Next/Done` + `focusManager.moveFocus` flow through the form. |
| 3 | **Image gallery** | Informative images need a meaningful `contentDescription`; `null` hides them. |
| 4 | **“Tap to play video” list** | Unique labels + `Role.Button`, not the same phrase repeated forever. |
| 5 | **Icon-only buttons** | The icon's `contentDescription` is the button's name — describe the *action*. |
| 6 | **Custom control (no role)** | Hand-drawn controls have no role/value until you add `Role` + `stateDescription`. |
| 7 | **Sliders** | A custom draggable is invisible to TalkBack; the Material `Slider` is adjustable. |
| 8 | **Custom slider done right** | A custom slider *can* be accessible: `progressSemantics` + `setProgress`. |
| 9 | **Switch with a label** | `Modifier.toggleable(role = Role.Switch)` makes the whole row one control. |
| 10 | **Radio button group** | `selectableGroup()` + `selectable(role = Role.RadioButton)` give role, state, and "1 of 3". |
| 11 | **Tabs (selectable)** | A real `TabRow`/`Tab` exposes tab role + selected state; coloured text doesn't. |
| 12 | **Inline links** | `withLink(LinkAnnotation.Url(...))` makes real, focusable links — coloured text doesn't. |
| 13 | **Headings** | `Modifier.semantics { heading() }` enables heading-by-heading navigation. |
| 14 | **Touch target size** | Targets must be ≥ 48dp; `IconButton` / `minimumInteractiveComponentSize()` handle it. |
| 15 | **Decorative images** | Set `contentDescription = null` for eye-candy so TalkBack isn't cluttered. |
| 16 | **Grouping related text** | `semantics(mergeDescendants = true)` reads a card as one item, not three fragments. |
| 17 | **Live region** | `liveRegion = LiveRegionMode.Polite` announces status changes without moving focus. |
| 18 | **Disabled controls** | Use `enabled = false` / `semantics { disabled() }` — dimming alone isn't announced. |
| 19 | **Colour-only status** | Never rely on colour alone — add text and/or a distinct icon shape. |
| 20 | **Gesture-only actions** | Hidden swipe/long-press actions exposed to assistive tech via `customActions`. |
| 21 | **Dynamic type** | `sp` text + self-sizing rows scale with the font setting; fixed-size, clipped rows don't. |
| 22 | **Colour contrast** | Material colour roles meet the WCAG 4.5:1 ratio; hard-coded pale grey fails it. |
| 23 | **Reduce motion** | Honour `ANIMATOR_DURATION_SCALE`; cross-fade instead of an endless spin. |
| 24 | **Media captions** | A caption strip + transcript give sound-only content a text alternative. |
| 25 | **Flashing content** | Convey status with a steady icon + text; never flash more than 3×/sec (WCAG 2.3.1). |

---

## Jetpack Compose accessibility cheat-sheet

```kotlin
// Names & descriptions
Icon(vector, contentDescription = "Share article")   // name an icon button
Image(painter, contentDescription = null)             // hide a decorative image

// Roles & state on custom/clickable things
Modifier.clickable(role = Role.Button, onClickLabel = "Play video") { … }
Modifier.toggleable(value, role = Role.Checkbox, onValueChange = { … })
Modifier.semantics { role = Role.Button; stateDescription = "On" }

// Selection (radios, tabs, single-choice)
Modifier.selectableGroup()                            // declares a group ("1 of 3")
Modifier.selectable(selected, role = Role.RadioButton, onClick = { … })

// Custom value controls (a custom slider, done right)
Modifier.progressSemantics(value, 0f..1f, steps = 0)  // announce as adjustable + range
Modifier.semantics { setProgress { target -> …; true } } // let AT change the value

// Disabled state (not just dimming)
Button(enabled = false) { … }                         // announced as "disabled"
Modifier.semantics { disabled() }                     // for custom controls

// Keyboard / focus
keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email)
keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })

// Structure
Modifier.semantics { heading() }                      // mark a heading
Modifier.semantics(mergeDescendants = true) {}        // group children into one node
Modifier.clearAndSetSemantics { contentDescription = "…" } // REPLACE subtree semantics

// Form fields & errors
OutlinedTextField(label = { Text("Email") }, isError = …, supportingText = { … })
Modifier.semantics { error("Enter a valid email") }

// Announcements
Modifier.semantics { liveRegion = LiveRegionMode.Polite }   // or .Assertive for urgent

// Touch targets
IconButton(onClick = …) { … }                         // 48dp by default
Modifier.minimumInteractiveComponentSize()
```

> ⚠️ **`clearAndSetSemantics {}` replaces, it doesn't merge.** With an empty
> block it wipes the node's text and any click action. Use
> `semantics(mergeDescendants = true) {}` when you want to keep the children's
> text but read them as one element.

---

## Project layout

```
app/src/main/java/com/example/a11yworkshop/
├── MainActivity.kt           # entry point, sets the Compose content
├── A11yWorkshopApp.kt         # navigation (home → demo)
├── Demo.kt                    # Demo / Explanation data model + the registry
├── ui/
│   ├── HomeScreen.kt          # the list of topics
│   ├── DemoScreen.kt          # the Inaccessible / Accessible / Why tabs
│   ├── components/CommonUi.kt # banners, code block, bullet lists
│   ├── theme/Theme.kt
│   └── demos/                 # one file per topic (FormDemo.kt, SliderDemo.kt, …)
```

To add a topic: create `ui/demos/MyDemo.kt` with a `val myDemo = Demo(...)` and
add it to the `demos` list in `Demo.kt`.
```
