# Release Guide

This guide covers producing a signed Android APK for direct distribution through itch.io, GitHub Releases, or another download host.

## Debug versus release APKs

The development build is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

It is suitable for local testing, but it is debuggable and signed with the computer's temporary Android debug key. Do not use it as the permanent public release.

A public release should use a dedicated signing key that is retained for the lifetime of the app. Android only permits an installed app to be updated by another APK signed with the same key.

## Decide the package ID first

The current application ID is:

```text
com.uselessapp
```

Before the first public release, consider changing it to a unique identifier such as:

```text
com.josephgardner.theuselessapp
```

The package ID becomes the app's permanent identity. Changing it later creates a separate app instead of an update.

## Create the signing key

The safest one-time process is through Android Studio:

1. Open the project in Android Studio.
2. Select **Build → Generate Signed App Bundle or APK**.
3. Select **APK**, then **Next**.
4. Next to **Key store path**, select **Create new**.
5. Save the keystore outside this repository, for example:

   ```text
   Documents/Useless App Signing/useless-app-release.jks
   ```

6. Use `useless-app` as the key alias.
7. Choose strong, unique keystore and key passwords.
8. Use a validity period of at least 25 years.
9. Enter the certificate owner information.
10. Back up the `.jks` file and its passwords in at least two secure locations.

Never commit a keystore, `keystore.properties`, or signing passwords. The repository's `.gitignore` excludes common signing files as an additional safeguard.

Losing the signing key means losing the ability to update APKs already installed outside Google Play.

Official reference: [Sign your app](https://developer.android.com/studio/publish/app-signing).

## Build the signed APK

Continue in Android Studio's signing wizard:

1. Select the newly created keystore and alias.
2. Select the `release` build variant.
3. Enable both signature versions offered by the wizard.
4. Finish the build and note the chosen output directory.
5. Rename the result clearly, for example:

   ```text
   the-useless-app-v1.0.0.apk
   ```

Before sharing it, install that exact APK on a physical phone and test every screen, sound, dark mode, and background/foreground transition.

## Replace a debug installation

A release-signed APK cannot update the debug-signed build currently used for testing. Uninstall the debug app once, then install the release APK:

```bash
adb uninstall com.uselessapp
adb install the-useless-app-v1.0.0.apk
```

Uninstalling clears local scores, settings, and achievements. If the final package ID changes, Android treats it as a separate app and both versions may coexist until the old one is removed.

## Publish on itch.io

Give the publisher:

- the signed, versioned APK;
- the screenshots in `docs/screenshots/`;
- a short description and feature list; and
- any required asset credits or licence notices.

On itch.io:

1. Create a new project.
2. Set **Classification** to **Game**.
3. Set **Kind of project** to **Downloadable**.
4. Use **In development** for early releases.
5. Choose **No payments** for a completely free download.
6. Upload the APK and mark the file as Android-compatible.
7. Add a cover image, screenshots, description, controls, and credits.
8. Keep the page in **Draft** while preparing it.
9. Use **Restricted** for invited testers or **Public** when the page is ready for everyone.

itch.io references: [creating a project page](https://itch.io/docs/creators/getting-started) and [visibility options](https://itch.io/docs/creators/access-control).

## Publish an update

Every update must:

1. Keep the same package ID.
2. Use the same signing key.
3. Increase `versionCode` in `app/build.gradle`.
4. Update `versionName` to a user-facing version such as `1.0.1`.
5. Build and test a new signed release APK.
6. Upload the new APK to the existing itch.io or GitHub release page.

Suggested version sequence:

| Release | `versionCode` | `versionName` | APK filename |
| --- | ---: | --- | --- |
| First public release | 1 | `1.0.0` | `the-useless-app-v1.0.0.apk` |
| First update | 2 | `1.0.1` | `the-useless-app-v1.0.1.apk` |
| Feature update | 3 | `1.1.0` | `the-useless-app-v1.1.0.apk` |

Users download the new APK and install it over the existing app. Android preserves their local progress when the package ID and signing key match.

## Asset check before public distribution

Confirm redistribution rights for every bundled font, photograph, music track, and sound effect. Preserve licence files and attribution where required. If rights cannot be documented, replace the asset before making the download public.
