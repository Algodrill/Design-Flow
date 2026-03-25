package com.algodrill.concerts.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.algodrill.designsystem.component.atom.Surface
import com.algodrill.designsystem.component.atom.ShimmerBox
import com.algodrill.designsystem.theme.FlowTheme

@Composable
fun ShimmerConcertCard(
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(FlowTheme.radius.xl),
    ) {
        Row(
            modifier = Modifier.padding(FlowTheme.space.m),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(FlowTheme.space.m),
        ) {
            ShimmerBox(
                modifier = Modifier.size(56.dp),
                shape = CircleShape,
            )

            Column {
                ShimmerBox(
                    modifier = Modifier
                        .width(140.dp)
                        .height(16.dp),
                )
                Spacer(modifier = Modifier.height(FlowTheme.space.xs))
                ShimmerBox(
                    modifier = Modifier
                        .width(200.dp)
                        .height(12.dp),
                )
            }
        }
    }
}
