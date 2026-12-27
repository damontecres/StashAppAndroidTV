package com.github.damontecres.stashapp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Button
import androidx.tv.material3.ButtonDefaults
import androidx.tv.material3.LocalContentColor
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.github.damontecres.stashapp.ui.DeviceType
import com.github.damontecres.stashapp.ui.LocalDeviceType
import com.github.damontecres.stashapp.ui.compat.DefaultButtonColors

@Composable
fun ExpandableButton(
    onClick: () -> Unit,
    iconContent: @Composable RowScope.() -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) = ExpandableButton(
    onClick = onClick,
    iconContent = iconContent,
    textContent = @Composable {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(end = 4.dp),
        )
    },
    modifier = modifier,
    onLongClick = onLongClick,
    enabled = enabled,
    contentPadding = contentPadding,
    interactionSource = interactionSource,
)

@Composable
fun ExpandableButton(
    onClick: () -> Unit,
    iconContent: @Composable RowScope.() -> Unit,
    textContent: @Composable RowScope.() -> Unit,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    if (LocalDeviceType.current == DeviceType.TV) {
        val focused by interactionSource.collectIsFocusedAsState()
        Button(
            onClick = onClick,
            modifier = modifier,
            onLongClick = onLongClick,
            enabled = enabled,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = {
                iconContent.invoke(this)
                AnimatedVisibility(focused) {
                    Spacer(Modifier.size(8.dp))
                    textContent.invoke(this@Button)
                }
            },
        )
    } else {
        // TODO this is kind of hack to force tv.Text to use the right color
        CompositionLocalProvider(
            LocalContentColor provides MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
        ) {
            // TODO handle long click
            Button(
                onClick = onClick,
                modifier = modifier,
                enabled = enabled,
                // TODO tv.ButtonColors' properties are internal, can't copy them, so use defaults
                colors = DefaultButtonColors,
                // TODO
//            shape = shape,
//            colors = colors,
//            border = border,
                contentPadding = contentPadding,
                interactionSource = interactionSource,
                content = {
                    iconContent.invoke(this)
                    Spacer(Modifier.size(8.dp))
                    textContent.invoke(this)
                },
            )
        }
    }
}
