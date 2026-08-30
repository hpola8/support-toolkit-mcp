package com.harshitha.supporttoolkit.model;

import java.time.Instant;

/**
 * Represents a support issue that has been escalated to a human agent.
 */
public record EscalationRecord(
        String escalationId,
        String ticketId,
        String reason,
        EscalationStatus status,
        Instant createdAt
) {
}
