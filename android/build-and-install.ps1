<#
.SYNOPSIS
    Builds the debug APK and installs + launches it on a connected Android device.

.DESCRIPTION
    This machine has no `gradle`/`java` on PATH and no Gradle wrapper jar, so the
    script wires up the toolchain that was discovered locally:
      - JDK 17   (Microsoft OpenJDK, under %LOCALAPPDATA%\nvdr-build)
      - Gradle   (the cached distribution under ~/.gradle/wrapper/dists)
      - Android SDK + adb (under %LOCALAPPDATA%\Android\Sdk)
    Edit the variables in the CONFIG block below if any of those paths change.

.EXAMPLE
    .\build-and-install.ps1                # build + install + launch
    .\build-and-install.ps1 -Clean         # clean build first
    .\build-and-install.ps1 -SkipInstall   # build only
    .\build-and-install.ps1 -NoLaunch      # build + install, don't launch
#>
[CmdletBinding()]
param(
    [switch]$Clean,
    [switch]$SkipInstall,
    [switch]$NoLaunch
)

$ErrorActionPreference = "Stop"
$ProjectDir = $PSScriptRoot
$AppId = "com.example.a11yworkshop"

# ---------------------------------------------------------------------------
# CONFIG — adjust these if your local toolchain moves.
# ---------------------------------------------------------------------------
$JavaHome = "C:\Users\Nitropc\AppData\Local\nvdr-build\jdk-extracted\jdk-17.0.19+10"
$Sdk      = "$env:LOCALAPPDATA\Android\Sdk"
$Adb      = "$Sdk\platform-tools\adb.exe"

# Prefer a real Gradle wrapper if one ever gets generated; otherwise use the
# newest cached Gradle distribution (needs >= 8.9 for AGP 8.7.x).
$GradleBat = if (Test-Path "$ProjectDir\gradlew.bat") {
    "$ProjectDir\gradlew.bat"
} else {
    Get-ChildItem "$env:USERPROFILE\.gradle\wrapper\dists" -Recurse -Filter "gradle.bat" -ErrorAction SilentlyContinue |
        Sort-Object FullName -Descending | Select-Object -First 1 -ExpandProperty FullName
}

# ---------------------------------------------------------------------------
# Sanity checks
# ---------------------------------------------------------------------------
if (-not (Test-Path "$JavaHome\bin\java.exe")) { throw "JDK not found at $JavaHome — update `$JavaHome." }
if (-not $GradleBat -or -not (Test-Path $GradleBat)) { throw "No Gradle found. Open once in Android Studio, or install Gradle >= 8.9." }
if (-not (Test-Path $Adb)) { throw "adb not found at $Adb — update `$Sdk." }

$env:JAVA_HOME = $JavaHome
$env:ANDROID_HOME = $Sdk
$env:ANDROID_SDK_ROOT = $Sdk

Write-Host "JDK    : $JavaHome" -ForegroundColor Cyan
Write-Host "Gradle : $GradleBat" -ForegroundColor Cyan
Write-Host "SDK    : $Sdk" -ForegroundColor Cyan

# ---------------------------------------------------------------------------
# Build
# ---------------------------------------------------------------------------
$tasks = @()
if ($Clean) { $tasks += "clean" }
$tasks += "assembleDebug"

Write-Host "`n>> Building: $($tasks -join ' ')" -ForegroundColor Green
& $GradleBat --project-dir $ProjectDir @tasks --no-daemon --console=plain
if ($LASTEXITCODE -ne 0) { throw "Gradle build failed (exit $LASTEXITCODE)." }

$apk = Join-Path $ProjectDir "app\build\outputs\apk\debug\app-debug.apk"
if (-not (Test-Path $apk)) { throw "Build reported success but APK is missing at $apk." }
Write-Host ">> APK: $apk ($([math]::Round((Get-Item $apk).Length/1MB,1)) MB)" -ForegroundColor Green

if ($SkipInstall) { Write-Host ">> -SkipInstall set; done." -ForegroundColor Yellow; return }

# ---------------------------------------------------------------------------
# Install + launch
# ---------------------------------------------------------------------------
$devices = (& $Adb devices) | Select-String "\tdevice$"
if (-not $devices) { throw "No authorized device. Plug in your phone, enable USB debugging, and accept the prompt." }
Write-Host "`n>> Installing on $($devices.Count) device(s)..." -ForegroundColor Green

& $Adb install -r -d $apk
if ($LASTEXITCODE -ne 0) { throw "adb install failed (exit $LASTEXITCODE)." }

if (-not $NoLaunch) {
    Write-Host ">> Launching $AppId" -ForegroundColor Green
    & $Adb shell monkey -p $AppId -c android.intent.category.LAUNCHER 1 | Out-Null
}

Write-Host "`nDone. App installed and launched on the device." -ForegroundColor Green
