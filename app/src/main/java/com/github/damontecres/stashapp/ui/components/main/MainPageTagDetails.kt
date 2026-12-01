package com.github.damontecres.stashapp.ui.components.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.github.damontecres.stashapp.api.fragment.TagData
import com.github.damontecres.stashapp.ui.ComposeUiConfig

@Composable
fun MainPageTagDetails(
    tag: TagData,
    uiConfig: ComposeUiConfig,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
    ) {
        MainPagerHeaderTitle(tag.name)

        Column(
            modifier = Modifier.alpha(0.75f),
        ) {
            // Description
            DetailsText(tag.description, Modifier.padding(vertical = 8.dp))
        }
    }
}
