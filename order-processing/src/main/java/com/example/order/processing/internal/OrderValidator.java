package com.example.order.processing.internal;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.OrderProcessingException;
import com.example.order.model.Product;

public final class OrderValidator {

    private OrderValidator() {
    }

    public static <T extends Product> void validate(T product) {
        if (product == null) {
            throw new OrderProcessingException("Товар не може бути null.");
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new OrderProcessingException("Назва товару не може бути порожньою.");
        }
        if (product.getPrice() <= 0) {
            throw new OrderProcessingException("Ціна товару має бути більшою за 0: " + product.getName());
        }
        if (product instanceof Electronics electronics && electronics.getWarrantyMonths() < 0) {
            throw new OrderProcessingException("Гарантія не може бути від'ємною: " + electronics.getWarrantyMonths());
        }
        if (product instanceof Clothing clothing && (clothing.getSize() == null || clothing.getSize().isBlank())) {
            throw new OrderProcessingException("Розмір одягу не може бути порожнім.");
        }
    }
}
