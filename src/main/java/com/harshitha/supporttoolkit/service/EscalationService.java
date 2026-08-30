package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.model.EscalationRecord;
import com.harshitha.supporttoolkit.model.EscalationStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EscalationService {

    // ConcurrentHashMap + AtomicLong so concurrent tool calls (multiple
    // agent sessions hitting the server at once) never corrupt state.
    // See NFR3.
    private final Map<String, EscalationRecord> escalations = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public EscalationRecord escalate(String ticketId, String reason) {
        String escalationId = "ESC-" + idSequence.getAndIncrement();
        EscalationRecord record = new EscalationRecord(
                escalationId,
                ticketId,
                reason,
                EscalationStatus.OPEN,
                Instant.now()
        );
        escalations.put(escalationId, record);
        return record;
    }

    public List<EscalationRecord> allEscalations() {
        return List.copyOf(escalations.values());
    }
}
