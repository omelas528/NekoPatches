# 🐾 NekoPatches

**Native Android TV first. Pastel by design.**

NekoPatches is an independent, experimental patch collection for Morphe, focused on **NekoTube**, a customised version of the native YouTube for Android TV application.

> Development preview: no native TV build has been validated for installation yet. Earlier mobile-to-TV experiments are legacy work, not the current architecture.

## NekoTube

The project targets the native television application rather than adapting the mobile interface. The aim is to preserve remote navigation, landscape layout and TV playback while developing compatible customisations.

| Initial development target | Value |
| --- | --- |
| Package | `com.google.android.youtube.tv` |
| Version | 8.08.300 |
| Architecture | armeabi-v7a |
| Minimum Android variant | Android 12L |
| Upstream patch reference | Morphe 2.6.0 |

## Roadmap

- [ ] Validate native TV split APK patching and signing.
- [ ] Integrate NekoTube branding and launcher assets.
- [ ] Verify installation, remote navigation, playback and account sign-in.
- [ ] Investigate porting compatible Morphe features, including playback customisation and SponsorBlock.
- [ ] Investigate Catppuccin Mocha, Macchiato, Frappé, Latte and OLED black themes.
- [ ] Validate Morphe Manager integration and automated patch distribution.

All roadmap items are planned, not advertised as working features.

## Downloads and testing

Follow [GitHub Actions](https://github.com/omelas528/NekoPatches/actions) for experimental builds and [Releases](https://github.com/omelas528/NekoPatches/releases) for published bundles. Earlier mobile-targeted artifacts are not native TV releases. Installation instructions will be provided once native TV compatibility is verified.

## Patch inventory

<!-- PATCHES_START -->
> **[v1.0.0-dev.1](https://github.com/omelas528/NekoPatches/releases/tag/v1.0.0-dev.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **2 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**YouTube**](PATCHES.md#youtube-comgoogleandroidyoutube) | 2 | `experimental 21.49.127` | [`com.google.android.youtube`](https://play.google.com/store/apps/details?id=com.google.android.youtube) |
| 2 | [**YouTube for Android TV**](PATCHES.md#youtube-for-android-tv-comgoogleandroidyoutubetv) | 1 | `experimental 8.08.300` | [`com.google.android.youtube.tv`](https://play.google.com/store/apps/details?id=com.google.android.youtube.tv) |
<!-- PATCHES_END -->

## Development

Development takes place on the `dev` branch. Build the patch bundle with `./gradlew buildAndroid`; output is located in `patches/build/libs/`. A successful compilation does not establish APK compatibility.

Report reproducible problems through [Issues](https://github.com/omelas528/NekoPatches/issues), including device model, Android version, app version and relevant logs without personal information.

## Credits and license

Built using the independent patching ecosystem provided by [Morphe](https://github.com/MorpheApp). Theme inspiration: [Catppuccin](https://github.com/catppuccin/catppuccin).

NekoPatches is not affiliated with Google, YouTube or the Morphe project. Original application APKs are not distributed here.

Patch source is licensed under the [GNU General Public License v3.0](LICENSE).
