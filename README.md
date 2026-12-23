# OpenCode Mobile: Huawei/Android fork

The OpenCode app for Android, adapted for Android 12 (API 31) and HarmonyOS 4.2.
The iOS app and its release workflow were removed from this fork.

| Folder | What | Stack |
| --- | --- | --- |
| [android/](android/) | OpenCode for Android (Huawei build) | Kotlin, Jetpack Compose, Gradle |
| [relay/](relay/) | Notify relay: completion callbacks to FCM | Cloudflare Worker, Bun |
| [packages/voice-logs/](packages/voice-logs/) | Developer voice log sink | TypeScript, Worker |

## Download the APK

Open the [latest GitHub release](https://github.com/argoagentic/opencode-mobile-huawei/releases/latest)
and install `opencode-android-huawei.apk`. It is the `release` build type (not debug, no `.debug`
package suffix, R8 minified) for Android 12 and newer. Current version: `0.9.15-huawei.1`
(versionCode `9151`, SHA-256 `B42867723079E2BDCA653272C2BCA4DD637DC6E19CC42752B3E5CBF5CC93AB1D`).

Install it on the phone or with `adb install -r opencode-android-huawei.apk`. The app package is
`ai.opencode.mobilecode`. See [android/docs/huawei.md](android/docs/huawei.md) for compatibility
notes and build commands.

## Branches and releases

`dev` is the default branch. Android changes live under `android/`; the compatibility notes are in
[android/docs/huawei.md](android/docs/huawei.md). The fork releases APKs from tags named
`huawei-v*` on GitHub Releases; the upstream Android workflow files remain in `.github/`.
