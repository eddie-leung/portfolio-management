package com.fabricgroup.portfoliomanagement.model;

import lombok.NonNull;
import lombok.Value;

import java.util.LinkedHashSet;
import java.util.SequencedSet;

@Value
public class Portfolio {

    SequencedSet<Fund> funds;

    public Portfolio() {
        funds = new LinkedHashSet<>();
    }

    public void setFunds(@NonNull SequencedSet<Fund> fundsToSet) {
        this.funds.clear();
        this.funds.addAll(fundsToSet);
    }

    public SequencedSet<Fund> getFunds() {
        return new LinkedHashSet<>(funds);
    }
}
