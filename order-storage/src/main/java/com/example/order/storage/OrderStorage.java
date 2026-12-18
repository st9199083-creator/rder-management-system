package com.example.order.storage;

import com.example.order.model.Product;
import com.example.order.processing.OrderProcessor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class OrderStorage {

    private final List<OrderProcessor<? extends Product>> orders = new CopyOnWriteArrayList<>();

    public void save(OrderProcessor<? extends Product> order) {
        if (order != null) {
            orders.add(order);
        }
    }

    public List<OrderProcessor<? extends Product>> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public <T extends Product> List<OrderProcessor<? extends Product>> filterByProductType(Class<T> type) {
        return orders.stream()
                .filter(order -> type.isInstance(order.getProduct()))
                .collect(Collectors.toList());
    }

    public int size() {
        return orders.size();
    }
}
