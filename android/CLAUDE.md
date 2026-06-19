# CLAUDE.md

Guidance for working in this repo. For the workshop-facing docs (demo catalog,
TalkBack gestures, accessibility cheat-sheet) see **README.md**.

## What this is

An Android / Jetpack Compose (Kotlin, Material 3) **workshop app** that teaches
accessible vs. inaccessible UI. The home screen lists components; each opens a
screen with three tabs: Inaccessible · Accessible · Why (live demos +
explanation + side-by-side code). There are no real images/videos/network —
system icons stand in so the focus stays on accessibility patterns.

## Build & install

This machine has **no `gradle`/`java` on PATH** and **no Gradle wrapper jar** in
the repo. Two ways to build:

1. **Android Studio** — Open the folder, sync, Run `app`. (Studio uses its own
   bundled Gradle/JDK and doesn't need the wrapper jar.)

2. **One command** (terminal) — from the project root:
   ```powershell
   pwsh -ExecutionPolicy Bypass -File .\build-and-install.ps1
   ```
   Flags: `-Clean` (clean first), `-SkipInstall` (build only), `-NoLaunch`.
   The script sets up the toolchain, runs `assembleDebug`, then
   `adb install -r -d` + launches `com.example.a11yworkshop`.

### Local toolchain (discovered, hard-coded in the script — edit if they move)
- **JDK 17**: `C:\Users\Nitropc\AppData\Local\nvdr-build\jdk-extracted\jdk-17.0.19+10`
  (Microsoft OpenJDK; the repeated `Datos de programa\…` paths are a recursive
  junction pointing at the same JDK — ignore them.)
- **Gradle 8.11.1**: cached at `~/.gradle/wrapper/dists/gradle-8.11.1-bin/…/bin/gradle.bat`
  (the script auto-discovers the newest cached dist; needs ≥ 8.9 for AGP 8.7.x).
- **Android SDK**: `%LOCALAPPDATA%\Android\Sdk` (adb at `platform-tools\adb.exe`).
- **Output APK**: `app\build\outputs\apk\debug\app-debug.apk`.
- Target device used so far: **Pixel 6a (bluejay)** over USB.

Manual equivalent of the script:
```powershell
$env:JAVA_HOME="C:\Users\Nitropc\AppData\Local\nvdr-build\jdk-extracted\jdk-17.0.19+10"
& "<…>\gradle-8.11.1\bin\gradle.bat" assembleDebug --no-daemon --console=plain
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r -d app\build\outputs\apk\debug\app-debug.apk
```

## Configuration decisions (non-obvious)

- **`compileSdk` / `targetSdk` = 36**, not 35. Only **android-36** is installed
  in the SDK; using 35 would force AGP to download the android-35 platform.
  AGP 8.7.3 is "tested up to" 35, so `gradle.properties` has
  `android.suppressUnsupportedCompileSdk=36` to silence the (harmless) warning.
  If you install platform 35 via SDK Manager, you can drop back to 35 + remove
  that flag.
- **`local.properties`** holds `sdk.dir` and is **machine-specific — do not
  commit it.** (No VCS is set up here yet, but keep it out if you add one.)
- **No `gradle-wrapper.jar` / `gradlew`** are committed (binaries). Generate them
  with the `wrapper` task from Studio or `gradle wrapper` if you want `./gradlew`.
- Toolchain: AGP 8.7.3 · Kotlin 2.0.21 (+ compose compiler plugin) ·
  Compose BOM 2024.12.01 (Compose 1.7.6) · minSdk 24 · JDK 17.

## Code layout

```
app/src/main/java/com/example/a11yworkshop/
├── MainActivity.kt            # entry point
├── A11yWorkshopApp.kt          # navigation (home → demo/{demoId})
├── Demo.kt                     # Demo + Explanation data model AND the `demos` registry
├── ui/HomeScreen.kt            # list of topics
├── ui/DemoScreen.kt            # the Inaccessible / Accessible / Why segmented tabs + ExplanationView
├── ui/components/CommonUi.kt   # DemoBanner, SectionTitle, MarkerList, CodeBlock
├── ui/theme/Theme.kt
└── ui/demos/*.kt               # ONE file per topic, each exposing `val xDemo = Demo(...)`
```

### Adding a demo
1. Create `ui/demos/MyDemo.kt` with `val myDemo = Demo(id, title, summary,
   inaccessible = { … }, accessible = { … }, explanation = Explanation(…))`.
2. Import it in `Demo.kt` and add `myDemo` to the `demos` list (list order =
   home-screen order).
3. Code-snippet strings in `Explanation` are Kotlin **raw strings** (`"""…"""`):
   avoid `$` (it interpolates) — use string concatenation in snippets instead.

## Compose accessibility gotchas (learned in this repo)

- **Do NOT** `import androidx.compose.foundation.layout.weight`. `weight` is a
  `RowScope`/`ColumnScope` **member extension** — it resolves automatically
  inside a `Row {}`/`Column {}`. Importing it pulls in an `internal` symbol and
  fails to compile (this exact bug bit `SwitchDemo.kt`).
- **`clearAndSetSemantics {}` REPLACES**, it does not merge. With an empty block
  it wipes the node's text and any click action. To group children while keeping
  their text, use `Modifier.semantics(mergeDescendants = true) {}`.
- **Don't chain `clearAndSetSemantics` after `clickable`** — it strips the click
  action that TalkBack activates. `clickable`/`toggleable`/`selectable` already
  merge their descendants into one node.
- Inline links use the Compose 1.7 API: `withLink(LinkAnnotation.Url(...))`
  inside `buildAnnotatedString` (requires Compose ≥ 1.7 / BOM ≥ 2024.09).
- Custom value controls (e.g. a hand-drawn slider) become operable with
  `Modifier.progressSemantics(value, range, steps)` + a `setProgress { … }`
  semantics action — see `CustomSliderDemo.kt`.

## Verifying a change on-device

```powershell
$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
& $adb shell dumpsys activity activities | Select-String "topResumedActivity"   # foregrounded?
& $adb logcat -d -t 400 | Select-String "a11yworkshop|FATAL|AndroidRuntime"     # crashed?
```
