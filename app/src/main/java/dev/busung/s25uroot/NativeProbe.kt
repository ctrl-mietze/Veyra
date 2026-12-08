/*
 * Veyra modification notice: modified from the Root My Galaxy Next source tree.
 * Upstream: rushiranpise and contributors; Root My Galaxy: BuSung-dev and contributors.
 * Modification: adapted for Veyra.
 * See the repository LICENSE, NOTICE and docs/UPSTREAM_MODIFICATIONS.md.
 */

package dev.busung.s25uroot

object NativeProbe {
    init {
        System.loadLibrary("s25u_native")
    }

    external fun run(): String

    /** Fast sysfs/proc visibility only; safe for main-thread hints, not authoritative on Samsung. */
    external fun isKernelSuVisibleQuick(): Boolean

    /** Full isolated KernelSU control-channel probe with visibility fallback. */
    external fun isKernelSuActive(): Boolean
}
