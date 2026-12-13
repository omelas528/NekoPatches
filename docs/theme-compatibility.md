# Catppuccin theme compatibility

Use the official Morphe YouTube Theme patch for background colors rather than
installing competing resource or runtime hooks. The upstream development source
already includes Mocha and Latte and supports custom background colors.

Reference: [Morphe BaseThemePatch](https://github.com/MorpheApp/morphe-patches/blob/dev/patches/src/main/kotlin/app/morphe/patches/shared/layout/theme/BaseThemePatch.kt).

Suggested custom colors (not a full palette implementation):

| Palette | Background | Text reference | Pink accent reference |
| --- | --- | --- | --- |
| Mocha | #181825 | #CDD6F4 | #F5C2E7 |
| Macchiato | #1E2030 | #CAD3F5 | #F5BDE6 |
| Frappe | #292C3C | #C6D0F5 | #F4B8E4 |
| Latte | #E6E9EF | #4C4F69 | #EA76CB |
| OLED Pink | #000000 | #CDD6F4 | #EEBEBE |

Choose the dark or light theme color as appropriate in the official Theme patch.
If the installed version offers in-app custom colors, prefer those to preserve
runtime switching. Patch-time custom background options can disable in-app
theme color switching. Text and accent values are design references, not
verified settings or automatically applied colors.

NekoPatches TV experiments do not currently modify theme resources.
Full palette support requires further investigation and testing against the
official theme engine. Do not treat these presets as a released NekoPatches
theme patch.
