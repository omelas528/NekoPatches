# Native YouTube TV target

Inspected user-supplied APKM: com.google.android.youtube.tv 8.05.300, version code 805300320, minimum API 29, armeabi-v7a, nodpi. Package metadata declares leanback and leanback_standalone. Archive contains base.apk (three DEX files), split_config.armeabi_v7a.apk, assets/cobalt_shell.pak, assets/icudtl.dat and native libchrobalt.so in the architecture split.

## Development gates

1. Keep mobile and TV package compatibility separate. Do not apply mobile fingerprints or theme hooks to TV by assumption.
2. Verify split APK processing and signing with Morphe Manager before distributing a TV patch. Preserve native libraries and all required splits.
3. Identify Java-to-Cobalt initialization and actual UI resource ownership before attempting palette injection. Native rendering is not evidence that Android XML colors control the TV interface.
4. Start with a narrowly scoped, opt-in TV patch only after identifying a concrete safe modification. Validate on the original target version.
5. Verify launch, remote focus, playback, HDR and account behavior on hardware before release. Compilation alone is insufficient.

Do not commit proprietary APKs, extracted native libraries or bundled Google assets. No TV patch compatibility is claimed yet.
