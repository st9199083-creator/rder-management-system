package com.example.order.threading;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Product;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductFactory {

    private static final String[] SIZES = {"S", "M", "L", "XL"};
    private final Faker faker = new Faker(Locale.ENGLISH);

    public Electronics createRandomElectronics() {
        return Electronics.builder()
                .id(faker.number().digits(5))
                .name(faker.commerce().productName() + " (Electronics)")
                .price(Double.parseDouble(faker.commerce().price(100, 2000).replace(',', '.')))
                .warrantyMonths(faker.number().numberBetween(6, 36))
                .build();
    }

    public Clothing createRandomClothing() {
        return Clothing.builder()
                .id(faker.number().digits(5))
                .name(faker.commerce().productName() + " (Clothing)")
                .price(Double.parseDouble(faker.commerce().price(20, 400).replace(',', '.')))
                .size(SIZES[faker.number().numberBetween(0, SIZES.length)])
                .build();
    }

    public List<Product> generateMixedProducts(int countPerCategory) {
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < countPerCategory; i++) {
            products.add(createRandomElectronics());
            products.add(createRandomClothing());
        }
        return products;
    }
}
