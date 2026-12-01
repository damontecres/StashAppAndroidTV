package com.github.damontecres.stashapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.tv.material3.ButtonDefaults
import androidx.tv.material3.Icon
import com.github.damontecres.stashapp.R

/**
 * Simple button for making edits
 */
@Composable
fun EditButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
) {
    ExpandableButton(
        onClick = onClick,
        onLongClick = onLongClick,
        modifier = modifier,
        contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
        iconContent = {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
            )
        },
        text = stringResource(R.string.stashapp_actions_edit),
    )
}
