package com.example.order.threading;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.OrderProcessingException;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProductFactory factory = new ProductFactory();
        OrderStorage storage = new OrderStorage();
        OrderThreadManager threadManager = new OrderThreadManager(storage);

        List<Product> products = factory.generateMixedProducts(3);
        List<OrderProcessor<? extends Product>> processors = new ArrayList<>();
        for (Product product : products) {
            processors.add(new OrderProcessor<>(product));
        }

        System.out.println("=== Багатопотокова обробка замовлень ===");
        threadManager.processOrdersInParallel(processors);

        System.out.println("\n=== Демонстрація обробки виключення ===");
        try {
            Electronics invalidProduct = Electronics.builder()
                    .id("ERR-1")
                    .name("Некоректний товар")
                    .price(-50.0)
                    .warrantyMonths(12)
                    .build();
            new OrderProcessor<>(invalidProduct);
        } catch (OrderProcessingException e) {
            System.out.println("Перехоплено виключення: " + e.getMessage());
        }

        System.out.println("\n=== Фільтрація замовлень: Electronics ===");
        List<OrderProcessor<? extends Product>> electronicsOrders = storage.filterByProductType(Electronics.class);
        electronicsOrders.forEach(OrderProcessor::processOrder);

        System.out.println("\n=== Фільтрація замовлень: Clothing ===");
        List<OrderProcessor<? extends Product>> clothingOrders = storage.filterByProductType(Clothing.class);
        clothingOrders.forEach(OrderProcessor::processOrder);

        System.out.println("\nУсього збережено замовлень у сховищі: " + storage.size());
    }
}
