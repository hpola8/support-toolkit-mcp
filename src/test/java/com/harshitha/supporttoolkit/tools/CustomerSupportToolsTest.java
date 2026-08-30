package com.harshitha.supporttoolkit.tools;

import com.harshitha.supporttoolkit.model.EscalationRecord;
import com.harshitha.supporttoolkit.model.KnowledgeSearchResult;
import com.harshitha.supporttoolkit.model.OrderLookupResult;
import com.harshitha.supporttoolkit.service.EscalationService;
import com.harshitha.supporttoolkit.service.KnowledgeBaseService;
import com.harshitha.supporttoolkit.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerSupportToolsTest {

    private CustomerSupportTools tools;

    @BeforeEach
    void setUp() {
        tools = new CustomerSupportTools(
                new OrderService(),
                new KnowledgeBaseService(),
                new EscalationService()
        );
    }

    @Test
    void lookupOrderStatus_returnsFound_forValidOrder() {
        OrderLookupResult result = tools.lookupOrderStatus("ORD-1002");

        assertTrue(result.found());
        assertEquals("Diego Alvarez", result.order().customerName());
    }

    @Test
    void lookupOrderStatus_rejectsMalformedOrderId() {
        OrderLookupResult result = tools.lookupOrderStatus("not-an-id");

        assertFalse(result.found());
        assertTrue(result.message().contains("not a valid format"));
    }

    @Test
    void lookupOrderStatus_rejectsBlankInput() {
        OrderLookupResult result = tools.lookupOrderStatus("   ");

        assertFalse(result.found());
    }

    @Test
    void lookupOrderStatus_returnsNotFound_forUnknownButValidId() {
        OrderLookupResult result = tools.lookupOrderStatus("ORD-9999");

        assertFalse(result.found());
        assertTrue(result.message().contains("No order found"));
    }

    @Test
    void searchKnowledgeBase_returnsMatchCountConsistentWithArticles() {
        KnowledgeSearchResult result = tools.searchKnowledgeBase("cancel");

        assertEquals(result.articles().size(), result.matchCount());
    }

    @Test
    void escalateToHuman_handlesMissingReasonGracefully() {
        EscalationRecord record = tools.escalateToHuman("TICKET-42", null);

        assertEquals("No reason provided by caller.", record.reason());
        assertEquals("TICKET-42", record.ticketId());
    }

    @Test
    void fr9_multiStepFlow_searchThenEscalateWhenNoMatch() {
        // Simulates the agent flow described in FR9: search first, and
        // only escalate if the knowledge base has nothing useful.
        KnowledgeSearchResult searchResult = tools.searchKnowledgeBase("quantum teleportation refund");
        assertEquals(0, searchResult.matchCount());

        EscalationRecord escalation = tools.escalateToHuman("TICKET-77", "No KB match for customer's issue");
        assertEquals("TICKET-77", escalation.ticketId());
    }
}
