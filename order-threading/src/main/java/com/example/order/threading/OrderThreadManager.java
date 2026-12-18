package com.example.order.threading;

import com.example.order.model.OrderProcessingException;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;

public class OrderThreadManager {

    private final OrderStorage storage;

    public OrderThreadManager(OrderStorage storage) {
        this.storage = storage;
    }

    public void processOrdersInParallel(List<OrderProcessor<? extends Product>> processors) {
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < processors.size(); i++) {
            OrderProcessor<? extends Product> processor = processors.get(i);
            Runnable orderTask = () -> {
                try {
                    processor.process();
                    storage.save(processor);
                } catch (OrderProcessingException e) {
                    System.err.println("Помилка обробки в потоці: " + e.getMessage());
                }
            };
            Thread thread = new Thread(orderTask, "OrderWorker-" + (i + 1));
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Потік було перервано: " + thread.getName());
            }
        }
    }
}
