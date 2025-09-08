package com.example.geektrust.model;

import lombok.NonNull;

import java.util.Set;

public interface MutualFundInvestor {

    boolean invest(@NonNull MutualFund... mutualFund);

    @NonNull
    Set<MutualFund> getFunds();
}
