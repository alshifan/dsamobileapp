package dev.dsamobileapp.codelabs.utils

import androidx.constraintlayout.widget.Guideline
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

/**
 * Applies system window insets as padding to a given view.
 *
 * This function is useful for Fragments that need to adjust their layout
 * to avoid overlapping with system UI elements like the status bar or
 * navigation bar.
 *
 * It requests that the window insets be dispatched to the view hierarchy
 * and then sets the view's padding based on the system bars insets.
 *
 * @param view The view to which the insets should be applied as padding.
 */
fun Fragment.applySafeContentInsets(
    guideLineTop: Guideline,
    guideLineBottom: Guideline,
    onInsets: (Insets) -> Unit = {},
    includeIme: Boolean = false,
) {
    // Request that the window insets be dispatched to this view.
    // This is necessary for the OnApplyWindowInsetsListener to be called.
    ViewCompat.requestApplyInsets(view!!)

    // Set an OnApplyWindowInsetsListener to apply the insets as padding.
    ViewCompat.setOnApplyWindowInsetsListener(view!!) { v, insets ->
        var insetTypes = WindowInsetsCompat.Type.systemBars() +
                WindowInsetsCompat.Type.displayCutout()
        if (includeIme) {
            insetTypes += WindowInsetsCompat.Type.ime()
        }

        val safeContent = insets.getInsets(insetTypes)
        guideLineTop.setGuidelineBegin(safeContent.top)
        guideLineBottom.setGuidelineEnd(safeContent.bottom)
        onInsets(safeContent)
        // Return CONSUMED to indicate that the insets have been fully handled.
        WindowInsetsCompat.CONSUMED
    }
}
