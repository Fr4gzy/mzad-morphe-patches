package app.mzad.patches.hidefeatured

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import com.android.tools.smali.dexlib2.Opcode

/**
 * Response handler for the ad listing screen (category / search results, endpoint
 * "/get-category-data"). It parses the server response with g88.B(), reads the product
 * list twice via no8.j(), then adds that list to the listing fragment (jk7).
 *
 * Mzad Qatar 28.6: Ldm4;->p(I[Lyc4;Lorg/json/JSONObject;)V
 */
object ListingResponseFingerprint : Fingerprint(
    definingClass = "Ldm4;",
    name = "p",
    returnType = "V",
    filters = listOf(
        // 0: ProductResponse = g88.B(json)
        methodCall(definingClass = "Lg88;", name = "B", opcode = Opcode.INVOKE_STATIC),
        // 1: response.j() null check
        methodCall(definingClass = "Lno8;", name = "j", returnType = "Ljava/util/List;"),
        // 2: list = response.j()
        methodCall(definingClass = "Lno8;", name = "j", returnType = "Ljava/util/List;"),
        // 3: first read of the page number (fragment.e) after the list is ready.
        //    Patch is inserted right before this instruction, with the list in v1.
        fieldAccess(definingClass = "Ljk7;", name = "e", opcode = Opcode.IGET)
    )
)
