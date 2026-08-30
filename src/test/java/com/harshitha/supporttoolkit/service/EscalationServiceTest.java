package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.model.EscalationRecord;
import com.harshitha.supporttoolkit.model.EscalationStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class EscalationServiceTest {

    private EscalationService escalationService;

    @BeforeEach
    void setUp() {
        escalationService = new EscalationService();
    }

    @Test
    void escalate_createsRecordWithOpenStatus() {
        EscalationRecord record = escalationService.escalate("TICKET-1", "No KB match found");

        assertNotNull(record.escalationId());
        assertEquals("TICKET-1", record.ticketId());
        assertEquals(EscalationStatus.OPEN, record.status());
    }

    @Test
    void escalate_generatesUniqueIds() {
        EscalationRecord first = escalationService.escalate("TICKET-1", "reason A");
        EscalationRecord second = escalationService.escalate("TICKET-2", "reason B");

        assertEquals(2, escalationService.allEscalations().size());
        assert !first.escalationId().equals(second.escalationId());
    }

    @Test
    void escalate_isThreadSafeUnderConcurrentCalls() throws InterruptedException {
        int callCount = 50;
        ExecutorService executor = Executors.newFixedThreadPool(10);
        CountDownLatch latch = new CountDownLatch(callCount);

        for (int i = 0; i < callCount; i++) {
            int idx = i;
            executor.submit(() -> {
                escalationService.escalate("TICKET-" + idx, "concurrent test");
                latch.countDown();
            });
        }

        latch.await(5, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(callCount, escalationService.allEscalations().size());
    }
}
