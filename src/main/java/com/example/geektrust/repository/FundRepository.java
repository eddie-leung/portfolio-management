package com.example.geektrust.repository;

import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import lombok.NonNull;

import java.util.SequencedSet;

public interface FundRepository {

    SequencedSet<Fund> getFundsByNames(String... fundNames);

    boolean containAllFunds(String... fundNames);

    boolean addStocks(@NonNull String fundName, @NonNull Stock... stocks);
}
