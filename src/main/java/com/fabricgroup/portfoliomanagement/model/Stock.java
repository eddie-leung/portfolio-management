package com.fabricgroup.portfoliomanagement.model;

import lombok.NonNull;
import lombok.With;

import java.util.Arrays;

public record Stock(@With String name) implements Overlappable {

    @Override
    public boolean isOverlapping(@NonNull Overlappable overlappable) {
        return this.name().equals(overlappable.name());
    }

    public static Stock of(String name) {
        return new Stock(name);
    }

    public static Stock[] of(String... stockNames) {
        return Arrays.stream(stockNames).map(Stock::of).toArray(Stock[]::new);
    }
}
