package com.harshitha.supporttoolkit.tools;

import com.harshitha.supporttoolkit.model.EscalationRecord;
import com.harshitha.supporttoolkit.model.KnowledgeSearchResult;
import com.harshitha.supporttoolkit.model.Order;
import com.harshitha.supporttoolkit.model.OrderLookupResult;
import com.harshitha.supporttoolkit.service.EscalationService;
import com.harshitha.supporttoolkit.service.KnowledgeBaseService;
import com.harshitha.supporttoolkit.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Every method here becomes a callable MCP tool once registered with a
 * ToolCallbackProvider (see McpToolConfig). Each tool:
 *   - validates its own input (FR7)
 *   - returns a structured, typed result rather than a raw string (FR6)
 *   - logs the call for traceability (FR8)
 *
 * This class is intentionally "thin": it holds no business logic itself,
 * it just adapts the service layer to the shape an AI agent expects.
 */
@Component
public class CustomerSupportTools {

    private static final Logger log = LoggerFactory.getLogger(CustomerSupportTools.class);
    private static final Pattern ORDER_ID_PATTERN = Pattern.compile("^ORD-\\d+$", Pattern.CASE_INSENSITIVE);

    private final OrderService orderService;
    private final KnowledgeBaseService knowledgeBaseService;
    private final EscalationService escalationService;

    public CustomerSupportTools(OrderService orderService,
                                 KnowledgeBaseService knowledgeBaseService,
                                 EscalationService escalationService) {
        this.orderService = orderService;
        this.knowledgeBaseService = knowledgeBaseService;
        this.escalationService = escalationService;
    }

    @Tool(description = "Look up the current status and details of a customer order by its order ID. "
            + "Order IDs look like 'ORD-1001'.")
    public OrderLookupResult lookupOrderStatus(
            @ToolParam(description = "The order ID, e.g. 'ORD-1001'") String orderId) {

        log.info("tool=lookupOrderStatus orderId={}", orderId);

        if (orderId == null || orderId.isBlank()) {
            return OrderLookupResult.invalidInput("orderId is required.");
        }
        if (!ORDER_ID_PATTERN.matcher(orderId.trim()).matches()) {
            return OrderLookupResult.invalidInput(
                    "orderId '" + orderId + "' is not a valid format. Expected something like 'ORD-1001'.");
        }

        return orderService.findByOrderId(orderId)
                .map(OrderLookupResult::found)
                .orElseGet(() -> OrderLookupResult.notFound(orderId));
    }

    @Tool(description = "Search the customer-support knowledge base for articles relevant to a query, "
            + "e.g. 'return policy' or 'delayed order'.")
    public KnowledgeSearchResult searchKnowledgeBase(
            @ToolParam(description = "Free-text search query") String query) {

        log.info("tool=searchKnowledgeBase query={}", query);

        List<com.harshitha.supporttoolkit.model.KnowledgeArticle> matches =
                knowledgeBaseService.search(query);

        return KnowledgeSearchResult.of(query, matches);
    }

    @Tool(description = "Escalate an unresolved support issue to a human agent. Use this when "
            + "searchKnowledgeBase returns no useful matches for the customer's problem.")
    public EscalationRecord escalateToHuman(
            @ToolParam(description = "An identifier for the support ticket or conversation") String ticketId,
            @ToolParam(description = "A short explanation of why this needs a human agent") String reason) {

        log.info("tool=escalateToHuman ticketId={} reason={}", ticketId, reason);

        String safeTicketId = (ticketId == null || ticketId.isBlank()) ? "UNSPECIFIED" : ticketId.trim();
        String safeReason = (reason == null || reason.isBlank())
                ? "No reason provided by caller."
                : reason.trim();

        return escalationService.escalate(safeTicketId, safeReason);
    }
}
