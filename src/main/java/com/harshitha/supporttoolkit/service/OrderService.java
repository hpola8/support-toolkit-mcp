package com.harshitha.supporttoolkit.service;

import com.harshitha.supporttoolkit.data.SeedData;
import com.harshitha.supporttoolkit.model.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final Map<String, Order> ordersById;

    public OrderService() {
        this.ordersById = SeedData.orders().stream()
                .collect(Collectors.toMap(Order::orderId, Function.identity()));
    }

    public Optional<Order> findByOrderId(String orderId) {
        if (orderId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(ordersById.get(orderId.trim().toUpperCase()));
    }

    public List<Order> allOrders() {
        return List.copyOf(ordersById.values());
    }
}
