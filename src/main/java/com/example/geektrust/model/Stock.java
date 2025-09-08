package com.example.geektrust.model;

import lombok.NonNull;
import lombok.Value;

@Value
public class Stock implements OverlappableStock, Cloneable {

    private String name;

    @Override
    public boolean isOverlapping(@NonNull OverlappableStock overlappableStock) {
        return this.getName().equals(overlappableStock.getName());
    }

    @Override
    public Stock clone() {
        return new Stock(this.getName());
    }
}
