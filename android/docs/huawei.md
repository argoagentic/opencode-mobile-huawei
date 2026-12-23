# Huawei and Android 12 (API 31)

This fork runs OpenCode Android on Android 12 (API 31), including Huawei phones on HarmonyOS 4.2
without Google Play services. The minimum SDK was lowered from 33 to 31 in
`build-logic/src/main/kotlin/OpenCodePlugins.kt`.

Current release: `0.9.15-huawei.1` (versionCode `9151`, package `ai.opencode.mobilecode`,
minSdk 31, targetSdk 37).

## What changed in 0.9.15-huawei.1

- Android client synced with upstream 0.9.15: reported hostnames from `GET /api/info`, server
  switching and pairing updates, transcript/event decoding fixes, and updated translations.
- All Android 12 / API 31 fallbacks below are kept from `0.8.30-huawei.1`.
- Release APK (`isDebuggable = false`, R8 minified, no `.debug` suffix) is signed with the same
  local sideload certificate as `0.8.30-huawei.1`, so it installs over that version and keeps its
  data.

## Compatibility changes below API 33

- Haptics: `VibrationAttributes.createForUsage` and `Vibrator.vibrate(effect, attributes)` exist
  only on API 33+. `HapticsClient` and `VoiceHapticEngine` fall back to `Vibrator.vibrate(effect)`
  on API 31 and 32.
- Receivers: every runtime receiver registration uses `ContextCompat.registerReceiver` instead of
  the API 33+ `registerReceiver(..., flags)` overload (`AgentFilePictureInPicture`,
  `LinkPreviewClient`, `SessionVoiceLabTriggers`, `LiveUpdateSystem`).
- Back handling: `ActivityBackCallback` registers `OnBackInvokedCallback` on API 33+ and an
  `OnBackPressedCallback` on `OnBackPressedDispatcher` below 33. Callers keep their priority
  (default, above default, overlay); on API 31 the dispatcher uses last-registered order.
  `MediaPredictiveBackHandler` calls the invoked action directly below 33 instead of animating the
  predictive back gesture.
- App language: `LocaleManager` and `LocaleConfig` are API 33+. On API 31 the settings row is
  hidden, `supported` is empty, the current app override is `null`, and system locales come from
  `resources.configuration.locales`.
- Notifications: on API 31 and 32 `permissionStatus` checks
  `NotificationManagerCompat.areNotificationsEnabled()` and `requestPermission` returns that
  status; the `POST_NOTIFICATIONS` runtime permission is only requested on API 33+.
- Dictation: `RecognitionSupport`, `checkRecognitionSupport`, `RecognitionModelDownloadListener`
  and `triggerModelDownload` are API 33+. Below 33 `SpeechSetup` treats support as unknown,
  tries the current language, and `install` returns `false`. Dictation still requires an installed
  system speech recognition service on the phone.
- Location: `Geocoder.getFromLocation(..., GeocodeListener)` is API 33+. Below 33 reverse geocoding
  runs the blocking overload on `Dispatchers.IO`.
- Shaders: `RuntimeShader`, `BitmapShader.setFilterMode` and `RuntimeShader.setInputBuffer` are
  API 33+. Below 33 the AGSL surfaces use fallbacks:
  - `AgentActivityOrb` draws its glow and LED dots with Compose canvas primitives.
  - `ConnectionScope` draws the EKG from the same CPU raster with Compose canvas dots.
  - `LivingOrbView` draws a radial gradient disc instead of the Wisp lens.
  - `ResonanceField` keeps the needle mesh and cells but skips the ground and mark shaders.
  - `AgentMessageReveal` skips its glow.
  - `CatchUpDriftField` draws nothing and `DotScopeView` shows an empty, semantics-clean box until
    the API 33+ shader surface is available.
- Image picking: on API 33+ `ComposerPickers.photosIntent` uses `MediaStore.ACTION_PICK_IMAGES`
  when it resolves; on API 31 and 32, or when the photo picker is missing, it falls back to
  `Intent.ACTION_OPEN_DOCUMENT` with image/video MIME types and `EXTRA_ALLOW_MULTIPLE`.
- File staging: `ComposerFileImport` reads the first 4096 bytes with `InputStream.read` instead of
  `readNBytes`, and `URLEncoder`/`URLDecoder` use the `String` charset overload.
- Version info: `AppVersion` calls `PackageManager.getPackageInfo(packageName, GET_META_DATA)`
  instead of the API 33+ `PackageInfoFlags` overload.

## HarmonyOS 4.2 notes

- There are no Google Play services, so FCM push is unavailable. Notifications work through the
  OpenCode server's live connection while the app is running; background push needs a relay or
  notification service that supports Huawei devices.
- Install the APK outside Google Play; the `release` build installs with package
  `ai.opencode.mobilecode` and no `.debug` suffix.
- Dictation needs a system speech recognition service with the needed language installed. On
  HarmonyOS without Google speech services, install a compatible voice input service or use
  keyboard dictation.
- Below API 33 AGSL shaders are unavailable, so the animated shader surfaces fall back to simpler
  drawing as listed above. The UI remains usable, but those visuals look simpler.
- HarmonyOS may kill background processes more aggressively than stock Android; keep the app in
  the protected apps list or disable battery optimization for OpenCode if the connection drops.

## Download and build

The ready-to-install APK is attached to the GitHub release:

```text
https://github.com/argoagentic/opencode-mobile-huawei/releases/latest/download/opencode-android-huawei.apk
```

`0.9.15-huawei.1` SHA-256:
`B42867723079E2BDCA653272C2BCA4DD637DC6E19CC42752B3E5CBF5CC93AB1D`.

Build locally with JDK 17 and Android SDK platform 37.1:

```powershell
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:JAVA_HOME = "$env:USERPROFILE\.jdks\jdk-17.0.20.1+1"
$env:OC_VERSION_NAME = "0.9.15-huawei.1"
$env:OC_VERSION_CODE = "9151"
cd android
.\gradlew.bat :app:assembleRelease --console=plain
```

The release build is `app/build/outputs/apk/release/app-release-unsigned.apk`. Align and sign it
for sideloading with `zipalign` and `apksigner` before installing:

```powershell
zipalign -p -f 4 app-release-unsigned.apk app-release-aligned.apk
apksigner sign --ks "$env:USERPROFILE\.android\debug.keystore" --ks-pass pass:android `
  --key-pass pass:android --ks-key-alias androiddebugkey `
  --v4-signing-enabled true --out opencode-android-huawei.apk app-release-aligned.apk
```

The release APK on GitHub Releases is built that way (`isDebuggable = false`, R8 minified, no
`.debug` package suffix) and signed locally for sideloading. The upstream `android-release.yml`
Google Play publishing workflow is unchanged and is not used by this fork.
