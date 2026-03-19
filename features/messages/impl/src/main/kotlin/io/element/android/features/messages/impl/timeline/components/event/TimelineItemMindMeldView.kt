/*
 * MindMeld: Custom Compose view for now.mindmeld.* timeline events.
 */

package io.element.android.features.messages.impl.timeline.components.event

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.element.android.features.messages.impl.timeline.components.layout.ContentAvoidingLayoutData
import io.element.android.features.messages.impl.timeline.model.event.MindMeldEventType
import io.element.android.features.messages.impl.timeline.model.event.TimelineItemMindMeldContent

@Composable
fun TimelineItemMindMeldView(
    content: TimelineItemMindMeldContent,
    onContentLayoutChange: (ContentAvoidingLayoutData) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // MindMeld: Header with event type badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = getMindMeldIcon(content.mindMeldType),
                fontSize = 16.sp,
            )
            Text(
                text = getMindMeldTitle(content.mindMeldType),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        // MindMeld: Description
        Text(
            text = getMindMeldDescription(content.mindMeldType, content.eventType),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private fun getMindMeldIcon(type: MindMeldEventType): String = when (type) {
    MindMeldEventType.NEGOTIATE_PROPOSE -> "\uD83D\uDCC5" // calendar
    MindMeldEventType.NEGOTIATE_COUNTER -> "\uD83D\uDD04" // arrows
    MindMeldEventType.NEGOTIATE_ACCEPT -> "\u2705" // check
    MindMeldEventType.NEGOTIATE_REJECT -> "\u274C" // x
    MindMeldEventType.PULSE_PING -> "\uD83D\uDC8C" // envelope
    MindMeldEventType.META_CAPABILITIES -> "\u2699\uFE0F" // gear
    MindMeldEventType.UNKNOWN -> "\uD83E\uDD16" // robot
}

private fun getMindMeldTitle(type: MindMeldEventType): String = when (type) {
    MindMeldEventType.NEGOTIATE_PROPOSE -> "Meeting Proposal"
    MindMeldEventType.NEGOTIATE_COUNTER -> "Counter Proposal"
    MindMeldEventType.NEGOTIATE_ACCEPT -> "Meeting Accepted"
    MindMeldEventType.NEGOTIATE_REJECT -> "Meeting Rejected"
    MindMeldEventType.PULSE_PING -> "Pulse Ping"
    MindMeldEventType.META_CAPABILITIES -> "Agent Capabilities"
    MindMeldEventType.UNKNOWN -> "MindMeld Event"
}

private fun getMindMeldDescription(type: MindMeldEventType, eventType: String): String = when (type) {
    MindMeldEventType.NEGOTIATE_PROPOSE -> "Your agent has proposed a meeting time."
    MindMeldEventType.NEGOTIATE_COUNTER -> "A counter-proposal has been made."
    MindMeldEventType.NEGOTIATE_ACCEPT -> "The meeting has been confirmed."
    MindMeldEventType.NEGOTIATE_REJECT -> "The meeting proposal was declined."
    MindMeldEventType.PULSE_PING -> "Time to reconnect with a contact."
    MindMeldEventType.META_CAPABILITIES -> "Agent capabilities updated."
    MindMeldEventType.UNKNOWN -> "MindMeld event: $eventType"
}
