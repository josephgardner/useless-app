# The Useless App

A deliberately pointless Android app: tap cats, antagonize dogs, type for no reason, and press a very large red button. The interface uses loose layouts, handwritten lettering, real animal cutouts, and an app-wide musical loop inspired by the playful energy of *The Impossible Quiz*.

<p align="center">
  <img src="docs/screenshots/home.png" width="250" alt="The Useless App home screen">
  <img src="docs/screenshots/cat-clicker.png" width="250" alt="Cat Clicker screen">
  <img src="docs/screenshots/settings.png" width="250" alt="Settings screen with volume controls">
</p>

## What is inside

- **Typing Sounds** — every typed character makes a louder, satisfyingly useless click.
- **The Big Button** — counts presses, throws random phrases around the screen, and unlocks an achievement at 100 presses. A session resets when the mode is left.
- **Cat Clicker** — moving cats award one point and make an angry-cat sound. Dogs cost five points, bark-fart, and remove up to two cats.
- **Achievements** — tracks typing, button, and Cat Clicker milestones across launches.
- **Settings** — persistent dark mode plus independent Music and Sound FX volume controls.
- **Background music** — the Maxwell theme loops quietly throughout the app and stops when the app is backgrounded.

## Design

The display font is Maya Script, paired with Comic Neue for supporting copy. Screens use native Android controls and programmatic layouts, with irregular spacing and varied card sizes to keep the app feeling more like a sketchbook than a conventional grid.

The original testing notes and visual references are preserved in [docs/useless-app-feedback.pdf](docs/useless-app-feedback.pdf).

## Run locally

Requirements:

- Android Studio with Android SDK 36
- JDK supported by Android Gradle Plugin 8.13
- An emulator or Android device running API 23 or newer

Open the repository in Android Studio, allow Gradle to sync, select the `app` configuration, and press **Run**.

To build from a terminal with a compatible Gradle installation:

```bash
gradle :app:assembleDebug
```

Install the resulting APK on a connected device:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

For signed APK creation, versioning, key management, and itch.io distribution, see [docs/release.md](docs/release.md).

## Project layout

```text
app/src/main/java/com/uselessapp/MainActivity.java  App UI, games, audio, and state
app/src/main/res/drawable/                          Photos and interface icons
app/src/main/res/font/                              Handwritten and body fonts
app/src/main/res/raw/                               Compressed sound and music assets
docs/                                               Feedback and screenshots
spec.md                                             Original product outline
```

## Asset note

The repository includes images, fonts, music, and effects supplied during prototyping. Confirm that you have the necessary redistribution rights for those bundled assets before publishing the app publicly.
