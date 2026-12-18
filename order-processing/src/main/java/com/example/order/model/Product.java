package com.example.order.model;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@ToString
public abstract class Product {
    private final String id;
    private final String name;
    private final double price;
}
