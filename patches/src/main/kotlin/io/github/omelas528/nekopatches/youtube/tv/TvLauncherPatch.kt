package io.github.omelas528.nekopatches.youtube.tv

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

@Suppress("unused")
val nekoTubeBrandingPatch = patch(
    name = "NekoTube branding",
    description = "Changes the native Android TV application label to NekoTube while preserving its launcher and playback architecture.",
    default = false
) {
    compatibleWith(Compatibility(
        name = "YouTube for Android TV",
        packageName = "com.google.android.youtube.tv",
        targets = listOf(AppTarget(version = "8.08.300", minSdk = 32, isExperimental = true))
    ))
    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            val app = manifest.elements("application").first()
            val launcher = (app.children("activity") + app.children("activity-alias"))
                .flatMap { it.children("intent-filter") }
                .firstOrNull { filter ->
                    filter.children("action").any { it.attribute("android:name") == "android.intent.action.MAIN" } &&
                    filter.children("category").any { it.attribute("android:name") == "android.intent.category.LEANBACK_LAUNCHER" }
                } ?: throw PatchException("Native Android TV launcher not found")
            app.setAttribute("android:label", "NekoTube")
        }
    }
}
