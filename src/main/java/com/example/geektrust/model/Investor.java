package com.example.geektrust.model;

import lombok.NonNull;
import lombok.Value;

import java.util.Set;
import java.util.stream.Collectors;

@Value
public class Investor implements MutualFundInvestor {

    private Set<MutualFund> funds;

    @Override
    public boolean invest(@NonNull MutualFund... mutualFunds) {
        return this.funds.addAll(Set.of(mutualFunds));
    }

    @Override
    public Set<MutualFund> getFunds() {
        return funds.stream().map(MutualFund::clone).collect(Collectors.toUnmodifiableSet());
    }
}
