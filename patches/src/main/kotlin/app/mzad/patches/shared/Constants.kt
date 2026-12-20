package app.mzad.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_MZAD = Compatibility(
        name = "Mzad Qatar",
        packageName = "com.mzadqatar.mzadqatar",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xD81E2B,
        targets = listOf(
            // Built and checked against this exact version (versionCode 353).
            // Class/method names in the app are obfuscated and change between releases,
            // so other versions will need the fingerprint updated.
            AppTarget(version = "28.6")
        )
    )
}
