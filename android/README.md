# OpenCode for Android (Huawei fork)

The OpenCode app for Android in Kotlin, Jetpack Compose and Material 3 Expressive, adapted for
Android 12 (API 31) and HarmonyOS 4.2. The upstream project lives in
[anomalyco/opencode-mobile](https://github.com/anomalyco/opencode-mobile); this fork removed the
iOS app and tracks Huawei compatibility in [docs/huawei.md](docs/huawei.md). Contributor and agent
rules are in [AGENTS.md](AGENTS.md); upstream parity notes remain in [docs/parity](docs/parity/README.md).

## Download

Install the `release` APK from the
[latest GitHub release](https://github.com/argoagentic/opencode-mobile-huawei/releases/latest):
[opencode-android-huawei.apk](https://github.com/argoagentic/opencode-mobile-huawei/releases/latest/download/opencode-android-huawei.apk).
It runs on Android 12 or newer, installs as `ai.opencode.mobilecode` (not the `.debug` package),
and is built with R8 minification. Current version: `0.9.15-huawei.1` (versionCode `9151`,
SHA-256 `B42867723079E2BDCA653272C2BCA4DD637DC6E19CC42752B3E5CBF5CC93AB1D`).

1. Open the APK link on the phone.
2. Allow installing apps from the browser when Android asks, then tap **Install**.
3. Open **OpenCode** and pair with your computer: run `opencode pair --remote` there or type
   `/pair` in OpenCode, then scan the code. **Enter a Server Manually** works too.

From a computer: `adb install -r opencode-android-huawei.apk`.

## Build

```sh
scripts/check.sh                 # assemble, lint and unit tests for every module (what CI runs)
./gradlew :app:assembleDebug     # app/build/outputs/apk/debug/app-debug.apk
./gradlew :app:assembleRelease   # app/build/outputs/apk/release/app-release-unsigned.apk
```

Needs JDK 17 and the Android SDK with platform 37.1. Sign the release APK with `apksigner`
before installing it; see [docs/huawei.md](docs/huawei.md) for the API 31 fallbacks and HarmonyOS
notes.

## License

OpenCode Android is licensed under the [MIT License](../LICENSE).
