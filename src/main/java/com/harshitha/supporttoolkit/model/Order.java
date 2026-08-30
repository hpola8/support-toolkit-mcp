package com.harshitha.supporttoolkit.model;

/**
 * A single customer order. Seeded, in-memory demo data only.
 */
public record Order(
        String orderId,
        String customerName,
        String itemDescription,
        OrderStatus status,
        String estimatedDelivery
) {
}
