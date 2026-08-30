package com.harshitha.supporttoolkit.model;

/**
 * Structured, always-parseable response for the lookupOrderStatus tool.
 * Success and failure both return this same shape so a calling agent
 * never has to distinguish "valid JSON" from "error string".
 */
public record OrderLookupResult(
        boolean found,
        Order order,
        String message
) {
    public static OrderLookupResult found(Order order) {
        return new OrderLookupResult(true, order, "Order located.");
    }

    public static OrderLookupResult notFound(String orderId) {
        return new OrderLookupResult(false, null,
                "No order found with ID '" + orderId + "'.");
    }

    public static OrderLookupResult invalidInput(String reason) {
        return new OrderLookupResult(false, null, reason);
    }
}
