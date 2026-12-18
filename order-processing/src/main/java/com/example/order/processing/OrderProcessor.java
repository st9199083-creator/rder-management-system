package com.example.order.processing;

import com.example.order.model.OrderProcessingException;
import com.example.order.model.Product;
import com.example.order.processing.internal.OrderValidator;
import lombok.Getter;

@Getter
public class OrderProcessor<T extends Product> {

    private final T product;

    public OrderProcessor(T product) {
        OrderValidator.validate(product);
        this.product = product;
    }

    public void process() {
        OrderValidator.validate(product);
        System.out.printf("[%s] Обробка замовлення: %s (ціна: %.2f)%n",
                Thread.currentThread().getName(),
                product.getName(),
                product.getPrice());
    }

    public static void processOrder(OrderProcessor<? extends Product> processor) {
        if (processor == null) {
            throw new OrderProcessingException("OrderProcessor не може бути null.");
        }
        processor.process();
    }
}
