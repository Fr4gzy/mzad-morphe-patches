package app.mzad.patches.hidefeatured

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.bytecodePatch
import app.mzad.patches.shared.Constants.COMPATIBILITY_MZAD
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction

private const val EXTENSION_CLASS = "Lapp/mzad/extension/HideFeaturedListings;"

@Suppress("unused")
val hideFeaturedListingsPatch = bytecodePatch(
    name = "Hide featured listings",
    description = "Removes listings marked \"Featured\" from category and search results.",
    default = true
) {
    compatibleWith(COMPATIBILITY_MZAD)

    extendWith("extensions/extension.mpe")

    execute {
        ListingResponseFingerprint.let {
            val insertIndex = it.instructionMatches[3].index
            // Register that receives "list = response.j()" (the move-result right after filter 2).
            val listRegister = it.method
                .getInstruction<OneRegisterInstruction>(it.instructionMatches[2].index + 1)
                .registerA

            it.method.addInstructions(
                insertIndex,
                """
                    invoke-static { v$listRegister }, $EXTENSION_CLASS->filter(Ljava/util/List;)Ljava/util/List;
                    move-result-object v$listRegister
                """
            )
        }
    }
}
