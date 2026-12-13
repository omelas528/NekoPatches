package io.github.omelas528.nekopatches.youtube.theme

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

@Suppress("unused")
val mochaBackgroundPatch = patch(
    name = "Experimental Catppuccin Mocha background",
    description = "Changes selected dark background resources. Use instead of the official Theme patch, not alongside it. Partial palette only.",
    default = false
) {
    compatibleWith(Compatibility(
        name = "YouTube",
        packageName = "com.google.android.youtube",
        targets = listOf(AppTarget(version = "21.49.127", minSdk = 29, isExperimental = true))
    ))
    execute {
        val palette = mapOf(
            "yt_sys_color_baseline_mobile_dark_default_base_background" to "#181825",
            "yt_sys_color_baseline_mobile_dark_default_raised_background" to "#313244",
            "yt_sys_color_baseline_dark_default_menu_background" to "#313244"
        )
        var changed = 0
        resourceXml("res/values/colors.xml").use { colors ->
            colors.elements("color").forEach { color ->
                val replacement = palette[color.attribute("name")]
                if (replacement != null) {
                    color.text = replacement
                    changed++
                }
            }
        }
        if (changed == 0) throw PatchException("No supported dark background resources found")
    }
}
