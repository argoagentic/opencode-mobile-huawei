# OpenCode Mobile (Huawei/Android fork): agent rules

This fork ships the Android app adapted for Android 12 (API 31) and HarmonyOS 4.2, the notify
relay and the shared packages. Read the AGENTS.md of the folder you work in before changing it;
each keeps its own rules, specs and verification. The upstream iOS app and its release workflow
are not part of this fork.

- Android: [android/AGENTS.md](android/AGENTS.md) (Huawei compatibility notes in `android/docs/huawei.md`)
- Relay: [relay/README.md](relay/README.md)
- Packages: `packages/*`

- Default branch is `dev`. Android releases from this fork use tags named `huawei-v*` and attach
  `opencode-android-huawei.apk` to the GitHub release; upstream tags are `android/v*`. The relay
  deploys from `dev` and `production`.
- Push notifications are native in OpenCode (`packages/core/src/push` in anomalyco/opencode). A
  change to the wire format touches that, `relay` and the Android app together.
