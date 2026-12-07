package org.akanework.gramophone.ui.components

import android.view.View
import android.view.ViewGroup
import androidx.annotation.StringRes
import androidx.appcompat.widget.TooltipCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.akanework.gramophone.R
import org.akanework.gramophone.ui.MainActivity

internal fun FloatingActionButton.bindShuffleButton(activity: MainActivity, @StringRes label: Int) {
    contentDescription = context.getText(label)
    TooltipCompat.setTooltipText(this, contentDescription)
    val margins = layoutParams as ViewGroup.MarginLayoutParams
    val originalEnd = margins.marginEnd
    val originalBottom = margins.bottomMargin
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
        val safeArea = insets.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        )
        val end = originalEnd + if (view.layoutDirection == View.LAYOUT_DIRECTION_RTL) {
            safeArea.left
        } else {
            safeArea.right
        }
        val playerInset = activity.findViewById<PlayerBottomSheet>(R.id.player_layout)
            ?.getBottomPadding() ?: 0
        val bottom = originalBottom + maxOf(playerInset, safeArea.bottom)
        val current = view.layoutParams as ViewGroup.MarginLayoutParams
        if (current.marginEnd != end || current.bottomMargin != bottom) {
            view.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                marginEnd = end
                bottomMargin = bottom
            }
        }
        insets
    }
    ViewCompat.requestApplyInsets(this)
}
