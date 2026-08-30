package com.harshitha.supporttoolkit.data;

import com.harshitha.supporttoolkit.model.KnowledgeArticle;
import com.harshitha.supporttoolkit.model.Order;
import com.harshitha.supporttoolkit.model.OrderStatus;

import java.util.List;

/**
 * Static, invented demo data. Nothing here reflects any real company's
 * product, customers, or business logic — purely a fixture so the tools
 * return realistic-looking results without an external database.
 */
public final class SeedData {

    private SeedData() {
    }

    public static List<Order> orders() {
        return List.of(
                new Order("ORD-1001", "Priya Nair", "Wireless Mouse", OrderStatus.DELIVERED, "2026-08-10"),
                new Order("ORD-1002", "Diego Alvarez", "Mechanical Keyboard", OrderStatus.SHIPPED, "2026-08-27"),
                new Order("ORD-1003", "Wei Chen", "27-inch Monitor", OrderStatus.OUT_FOR_DELIVERY, "2026-08-25"),
                new Order("ORD-1004", "Fatima Rahman", "USB-C Hub", OrderStatus.PROCESSING, "2026-08-30"),
                new Order("ORD-1005", "Liam O'Brien", "Laptop Stand", OrderStatus.DELAYED, "2026-09-02"),
                new Order("ORD-1006", "Ana Costa", "Noise-Cancelling Headphones", OrderStatus.DELIVERED, "2026-08-05"),
                new Order("ORD-1007", "Samuel Osei", "Webcam", OrderStatus.CANCELLED, "-"),
                new Order("ORD-1008", "Hana Kobayashi", "Desk Lamp", OrderStatus.SHIPPED, "2026-08-28"),
                new Order("ORD-1009", "Marcus Johnson", "External SSD 1TB", OrderStatus.PROCESSING, "2026-08-31"),
                new Order("ORD-1010", "Elena Petrova", "Ergonomic Chair", OrderStatus.OUT_FOR_DELIVERY, "2026-08-26")
        );
    }

    public static List<KnowledgeArticle> articles() {
        return List.of(
                new KnowledgeArticle(
                        "KB-01",
                        "How do I track my order?",
                        "You can track your order status any time using your order ID. "
                                + "Status updates include Processing, Shipped, Out for Delivery, and Delivered.",
                        List.of("tracking", "order", "status")
                ),
                new KnowledgeArticle(
                        "KB-02",
                        "What is your return policy?",
                        "Items can be returned within 30 days of delivery in original condition. "
                                + "Refunds are issued to the original payment method within 5-7 business days.",
                        List.of("returns", "refund", "policy")
                ),
                new KnowledgeArticle(
                        "KB-03",
                        "My order shows as delayed, what should I do?",
                        "Delays are usually caused by carrier volume or weather. If an order has been "
                                + "delayed more than 5 business days past the estimate, it can be escalated "
                                + "for manual review.",
                        List.of("delay", "shipping", "order")
                ),
                new KnowledgeArticle(
                        "KB-04",
                        "How do I cancel an order?",
                        "Orders can be cancelled free of charge only while in Processing status. "
                                + "Once an order has shipped, it must be returned after delivery instead.",
                        List.of("cancel", "order")
                ),
                new KnowledgeArticle(
                        "KB-05",
                        "Do you ship internationally?",
                        "Currently, shipping is available within the country of purchase only. "
                                + "International shipping is on our roadmap but not yet supported.",
                        List.of("shipping", "international")
                ),
                new KnowledgeArticle(
                        "KB-06",
                        "How do I update my shipping address?",
                        "Shipping addresses can be updated only before an order enters Processing. "
                                + "Contact support immediately if an order needs an address correction.",
                        List.of("address", "shipping", "order")
                ),
                new KnowledgeArticle(
                        "KB-07",
                        "What payment methods are accepted?",
                        "We accept major credit and debit cards, along with common digital wallets. "
                                + "Payment is authorized at checkout and captured when the order ships.",
                        List.of("payment", "billing")
                ),
                new KnowledgeArticle(
                        "KB-08",
                        "How do I contact a human agent?",
                        "If self-service options don't resolve your issue, your case can be escalated "
                                + "to a human support agent, who will follow up within one business day.",
                        List.of("escalation", "support", "human")
                )
        );
    }
}
