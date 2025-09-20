package com.example.geektrust.model;

import lombok.NonNull;
import lombok.Value;

import java.util.LinkedHashSet;
import java.util.SequencedSet;

@Value
public class Portfolio {

    private SequencedSet<Fund> funds;

    public Portfolio() {
        funds = new LinkedHashSet<>();
    }

    public Portfolio(@NonNull LinkedHashSet<Fund> funds) {
        this();
        this.funds.addAll(funds);
    }

    public void setFunds(@NonNull SequencedSet<Fund> fundsToSet) {
        this.funds.clear();
        this.funds.addAll(fundsToSet);
    }

    public SequencedSet<Fund> getFunds() {
        return new LinkedHashSet<>(funds);
    }
}
