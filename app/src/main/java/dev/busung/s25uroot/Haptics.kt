/*
 * Veyra modification notice: modified from the Root My Galaxy Next source tree.
 * Upstream: rushiranpise and contributors; Root My Galaxy: BuSung-dev and contributors.
 * Modification: adapted for Veyra.
 * See the repository LICENSE, NOTICE and docs/UPSTREAM_MODIFICATIONS.md.
 */

package ctrl.mietze.veyraroot

import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.View

internal fun clickHaptic(
    view: View,
    sound: UiSoundKind? = UiSoundKind.Button,
) {
    view.performHapticFeedback(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            HapticFeedbackConstants.CONFIRM
        } else {
            HapticFeedbackConstants.LONG_PRESS
        },
    )
    sound?.let { UiSoundEngine.play(view.context, it) }
}
