/*
 * MindMeld: Custom event content types for now.mindmeld.* events.
 */

package io.element.android.features.messages.impl.timeline.model.event

/**
 * Content for MindMeld custom events (now.mindmeld.*).
 * Renders as rich cards for known event types, or a generic fallback for unknown ones.
 */
data class TimelineItemMindMeldContent(
    /** The full event type string, e.g. "now.mindmeld.negotiate.propose" */
    val eventType: String,
    /** The MindMeld event subtype extracted from the event type */
    val mindMeldType: MindMeldEventType,
    /** Raw JSON body for fallback display */
    val rawBody: String? = null,
) : TimelineItemEventContent {
    override val type: String = "TimelineItemMindMeldContent"
}

enum class MindMeldEventType {
    NEGOTIATE_PROPOSE,
    NEGOTIATE_COUNTER,
    NEGOTIATE_ACCEPT,
    NEGOTIATE_REJECT,
    PULSE_PING,
    META_CAPABILITIES,
    UNKNOWN;

    companion object {
        fun fromEventType(eventType: String): MindMeldEventType {
            return when (eventType) {
                "now.mindmeld.negotiate.propose" -> NEGOTIATE_PROPOSE
                "now.mindmeld.negotiate.counter" -> NEGOTIATE_COUNTER
                "now.mindmeld.negotiate.accept" -> NEGOTIATE_ACCEPT
                "now.mindmeld.negotiate.reject" -> NEGOTIATE_REJECT
                "now.mindmeld.pulse.ping" -> PULSE_PING
                "now.mindmeld.meta.capabilities" -> META_CAPABILITIES
                else -> UNKNOWN
            }
        }
    }
}
