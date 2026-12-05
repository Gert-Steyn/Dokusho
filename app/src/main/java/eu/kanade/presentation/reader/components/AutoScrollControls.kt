package eu.kanade.presentation.reader.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import eu.kanade.presentation.theme.TachiyomiPreviewTheme
import mihon.icons.lucide.Lucide
import mihon.icons.lucide.icons.Minus
import mihon.icons.lucide.icons.Play
import mihon.icons.lucide.icons.Plus
import mihon.presentation.core.util.isTabletUi
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.theme.GRadius
import tachiyomi.presentation.core.theme.GSize
import tachiyomi.presentation.core.theme.GSpace
import tachiyomi.presentation.core.theme.Graphite

/**
 * Buttons to speed up, start and slow down scrolling or turning pages on their own, above the chapter navigator.
 */
@Composable
fun AutoScrollControls(
    onFaster: () -> Unit,
    onStart: () -> Unit,
    onSlower: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Match with the chapter navigator
    val horizontalPadding = if (isTabletUi()) GSpace.s6 else GSpace.s3
    // Match with the bar background set in ReaderAppBars and ChapterNavigator
    val backgroundColor = Graphite.colors.raised
        .copy(alpha = if (isSystemInDarkTheme()) 0.9f else 0.95f)
    val buttonColor = IconButtonDefaults.filledIconButtonColors(
        containerColor = backgroundColor,
        contentColor = Graphite.colors.textMuted,
    )

    Column(
        modifier = modifier.padding(horizontal = horizontalPadding),
        verticalArrangement = Arrangement.spacedBy(GSpace.s3),
    ) {
        FilledIconButton(onClick = onFaster, colors = buttonColor, shape = GRadius.control) {
            Icon(
                imageVector = Lucide.Icons.Plus,
                contentDescription = stringResource(MR.strings.action_auto_scroll_faster),
                modifier = Modifier.size(GSize.icon),
            )
        }
        FilledIconButton(onClick = onStart, colors = buttonColor, shape = GRadius.control) {
            Icon(
                imageVector = Lucide.Icons.Play,
                contentDescription = stringResource(MR.strings.action_start_auto_scroll),
                modifier = Modifier.size(GSize.icon),
            )
        }
        FilledIconButton(onClick = onSlower, colors = buttonColor, shape = GRadius.control) {
            Icon(
                imageVector = Lucide.Icons.Minus,
                contentDescription = stringResource(MR.strings.action_auto_scroll_slower),
                modifier = Modifier.size(GSize.icon),
            )
        }
    }
}

@Preview
@Composable
private fun AutoScrollControlsPreview() {
    TachiyomiPreviewTheme {
        AutoScrollControls(onFaster = {}, onStart = {}, onSlower = {})
    }
}
