package io.github.omelas528.nekopatches.youtube.mobile

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

@Suppress("unused")
val nekoTubeMobileBrandingPatch = patch(
    name = "NekoTube Mobile branding",
    description = "Changes the native mobile YouTube label while retaining its touch interface.",
    default = false
) {
    compatibleWith(Compatibility(
        name = "YouTube for Android",
        packageName = "com.google.android.youtube",
        targets = listOf(AppTarget(version = "21.35.448", isExperimental = true))
    ))
    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            val app = manifest.elements("application").first()
            val launchers = (app.children("activity") + app.children("activity-alias"))
                .filter { component ->
                    component.children("intent-filter").any { filter ->
                        filter.children("action").any { it.attribute("android:name") == "android.intent.action.MAIN" } &&
                        filter.children("category").any { it.attribute("android:name") == "android.intent.category.LAUNCHER" }
                    }
                }
            if (launchers.none()) throw PatchException("Native mobile launcher not found")
            app.setAttribute("android:label", "NekoTube")
            launchers.forEach { it.setAttribute("android:label", "NekoTube") }
        }
    }
}
