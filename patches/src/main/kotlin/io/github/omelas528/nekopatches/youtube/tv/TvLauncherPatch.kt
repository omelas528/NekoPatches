package io.github.omelas528.nekopatches.youtube.tv

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

@Suppress("unused")
val tvLauncherPatch = patch(
    name = "Experimental TV launcher",
    description = "Adds a Leanback launcher entry. Does not replace the mobile interface or guarantee remote navigation.",
    default = false
) {
    compatibleWith(Compatibility(
        name = "YouTube",
        packageName = "com.google.android.youtube",
        targets = listOf(
            AppTarget(version = "21.35.448", minSdk = 29, isExperimental = true),
            AppTarget(version = "21.49.127", minSdk = 29, isExperimental = true)
        )
    ))
    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            val app = manifest.elements("application").first()
            val launcher = (app.children("activity") + app.children("activity-alias"))
                .flatMap { it.children("intent-filter") }
                .firstOrNull { filter ->
                    filter.children("action").any { it.attribute("android:name") == "android.intent.action.MAIN" } &&
                    filter.children("category").any { it.attribute("android:name") == "android.intent.category.LAUNCHER" }
                } ?: throw PatchException("YouTube launcher intent filter not found")
            if (launcher.children("category").none { it.attribute("android:name") == "android.intent.category.LEANBACK_LAUNCHER" }) {
                launcher.appendChild("category") {
                    setAttribute("android:name", "android.intent.category.LEANBACK_LAUNCHER")
                }
            }
            val touch = manifest.elements("uses-feature").filter {
                it.attribute("android:name") == "android.hardware.touchscreen"
            }
            if (touch.none()) {
                manifest.root.appendChild("uses-feature") {
                    setAttribute("android:name", "android.hardware.touchscreen")
                    setAttribute("android:required", "false")
                }
            } else touch.forEach { it.setAttribute("android:required", "false") }
        }
    }
}
