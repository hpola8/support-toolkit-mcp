package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void findByOrderId_returnsOrder_whenIdExists() {
        Optional<Order> result = orderService.findByOrderId("ORD-1001");

        assertTrue(result.isPresent());
        assertEquals("Priya Nair", result.get().customerName());
    }

    @Test
    void findByOrderId_isCaseInsensitive() {
        Optional<Order> result = orderService.findByOrderId("ord-1001");

        assertTrue(result.isPresent());
    }

    @Test
    void findByOrderId_returnsEmpty_whenIdDoesNotExist() {
        Optional<Order> result = orderService.findByOrderId("ORD-9999");

        assertFalse(result.isPresent());
    }

    @Test
    void findByOrderId_returnsEmpty_whenIdIsNull() {
        assertFalse(orderService.findByOrderId(null).isPresent());
    }

    @Test
    void allOrders_returnsSeededData() {
        assertEquals(10, orderService.allOrders().size());
    }
}
