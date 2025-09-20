package com.example.geektrust.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.Value;
import lombok.With;

import java.util.Arrays;

@Value
@Getter
public class Stock implements Overlappable, Cloneable {

    @With
    private String name;

    @Override
    public boolean isOverlapping(@NonNull Overlappable overlappable) {
        return this.getName().equals(overlappable.getName());
    }

    @Override
    public Stock clone() {
        return new Stock(this.getName());
    }

    public static Stock of(String name) {
        return new Stock(name);
    }

    public static Stock[] of(String... stockNames) {
        return Arrays.stream(stockNames).map(Stock::of).toArray(Stock[]::new);
    }
}
