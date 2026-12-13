package io.github.omelas528.nekopatches.youtube.tv

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

@Suppress("unused")
val tvLandscapePatch = patch(
    name = "Experimental TV landscape",
    description = "Requests sensor-independent landscape orientation for the YouTube launcher activity. Does not implement a TV interface or D-pad navigation.",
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
                .firstOrNull { activity ->
                    activity.children("intent-filter").any { filter ->
                        filter.children("action").any { it.attribute("android:name") == "android.intent.action.MAIN" } &&
                        filter.children("category").any { it.attribute("android:name") == "android.intent.category.LAUNCHER" }
                    }
                } ?: throw PatchException("YouTube launcher activity not found")
            val target = launcher.attribute("android:targetActivity")
                ?: launcher.attribute("android:name")
                ?: throw PatchException("Launcher activity name not found")
            val activity = app.children("activity").firstOrNull {
                it.attribute("android:name") == target
            } ?: throw PatchException("Launcher target activity not found")
            activity.setAttribute("android:screenOrientation", "landscape")
        }
    }
}
