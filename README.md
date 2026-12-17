[**English**](README.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [Português](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [简体中文](README.zh-CN.md)

# WalkChime — the timer that waits for you

**Time your rest. Move at your own pace.**

A free interval timer for Android. Set your rest time and walk for as long as you like. WalkChime logs your walk and starts the next countdown when you tap the finish flag.

**[Download the latest APK](https://github.com/SergeK76/WalkChime/releases/latest)** · Android 8.0+ · about 13 MB · no internet access, ads, or tracking

## Why I built WalkChime

Someone close to me was learning to walk on crutches after a hip replacement. The routine was simple. Get up regularly, walk a little, then rest again. We knew how long each rest should last. Walking time depended on how they felt that day.

I wanted a timer that would remind us to get up, then wait for the walk to end. I couldn’t find one that fit, so I built it.

## How a round works

| Stage | Fixed interval timer | WalkChime in walk mode |
| --- | --- | --- |
| Rest | Set in advance | Set in advance |
| Start walking | On schedule | The alert repeats until you tap Start walk |
| Walk duration | Set in advance | A stopwatch measures how long you walk |
| Next rest | When time runs out | When you tap Finish walk |

## Standard mode

Set the timer for 30 minutes, for example. When time runs out, the alert repeats until you tap **OK** in the app or notification. That starts another 30 minutes. Repeat as often as you like.

## Walk mode

1. Turn on walk mode in **Settings → Walks**. Choose a rest interval and start the timer.
2. When the alert sounds, tap **Start walk**. The alert stops and the stopwatch starts. The screen and notification show today’s walk number.
3. Tap the **Finish walk** flag. WalkChime saves the walk and starts your next rest immediately.

Walk for two minutes today and five tomorrow with the same settings.

## Audiobooks on your walks

Choose a folder of audiobooks, podcasts or music. Files play in order as you walk. Playback stops when you finish. On your next walk, the player goes back 30 seconds to help you pick up the thread.

Use the mini player, lock screen or Bluetooth headphones to control playback. Audio pauses during calls and when headphones disconnect. The stopwatch keeps running.

## Walk history

Tap the chart icon to see when each walk started and how long it lasted. Compare walk counts and total walking time by day, week, month or year.

## When to use WalkChime

* During recovery if your clinician recommends alternating walks and rest after surgery or injury.
* For regular walks to get moving throughout the day.
* For workouts and stretches where you finish a set after a certain number of reps.
* For screen breaks while working or studying.

## More features

* **Pause anytime:** pause and resume the timer in the app or from its notification.
* **Set an interval:** choose hours (`00–23`), minutes (`00–59`), and seconds (`00–59`) with scroll wheels, or use a preset. Long-press a preset to change its time. The last four intervals you started appear below the presets for quick reuse.
* **Choose alert sounds:** preview system alarm, notification, and ringtone sounds, or select an audio file from your device. A separate switch turns sound off without losing your selected sound.
* **Use vibration and flash:** enable vibration or the camera flash for alerts. The app also offers a test vibration.
* **Control the screen:** wake the screen when an alert starts or keep it on while the timer runs.
* **Choose a display and theme:** use the 3D orbit or classic digits, and switch between light and dark themes. Portrait and landscape layouts are supported. Pick one of six color palettes for each theme.
* **Use your language:** English, Russian, Spanish, Portuguese, German, French, Simplified Chinese, Hindi, and Italian.
* **Keep timing in the background:** each lap end is scheduled as an Android alarm clock, so the signal arrives on time with the screen off and in battery saver mode. A foreground service keeps the timer running, and if Android closes the app, the timer restores itself.

## Privacy

Your data stays on your device. The app works without internet access, accounts, ads, subscriptions, in-app purchases or analytics.

## Installation

1. **[Download the latest APK](https://github.com/SergeK76/WalkChime/releases/latest)**
2. Open the downloaded APK. If Android asks, allow installation from this source.
3. For more reliable background timing, allow notifications and set WalkChime's battery use to **Unrestricted** in Android settings.

## Support the project

Star the project on GitHub, share it with a friend or [suggest a feature or report a bug](https://github.com/SergeK76/WalkChime/issues). I’d love to hear how you use WalkChime.

## License

[GPL-3.0](LICENSE)

<details>
<summary>For developers — building the APK, GitHub Actions and project layout</summary>

## Build the APK locally

You need JDK 17 and Android SDK Platform 34 with Build Tools 34.0.0. You can install the Android SDK through Android Studio. The Wrapper downloads Gradle 8.7 the first time you run it. If Gradle cannot find the Android SDK, set its path in `local.properties` in the project root (`sdk.dir=/path/to/Android/Sdk`). This machine-specific file is ignored by Git.

Run this from the project root:

* macOS / Linux: `./gradlew assembleDebug`
* Windows: `gradlew.bat assembleDebug`

The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.
Local builds above are for development. To build an update that matches GitHub Actions, use `prepareReleaseApk` with the project signing key configured in `~/.android/looptimer/`.
Find the signed APK in `app/build/outputs/distribution/`.

## Download an APK from GitHub Actions

GitHub builds automatically when changes reach `main`. Download published APKs from [Releases](https://github.com/SergeK76/WalkChime/releases). To run a build manually:

1. Open the repository's **Actions** tab and select **Build Android APK**.
2. Click **Run workflow**, choose the `main` branch, and start the run.
3. After a successful run, download the `WalkChime_<version>` artifact. It contains `WalkChime_<version>.apk`.
4. Extract the archive on your Android device and install the APK. Android may ask you to allow installation from that source.
5. For more reliable background timing, allow notifications and set WalkChime's battery use to **Unrestricted** in Android settings.

## Project layout

* `app/src/main/java/io/github/sergek76/looptimer/` — app screen, timer service, settings, and translations.
* `app/src/main/res/` — Android resources and launcher icon.
* `gradle/wrapper/`, `gradlew`, and `gradlew.bat` — the Gradle Wrapper.
* `.github/workflows/build_apk.yml` — APK build and release workflow.

</details>
