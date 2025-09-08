package com.example.geektrust.repository;

import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import lombok.NonNull;

import java.util.Set;

public interface FundRepository {

    Set<Fund> getFundsByNames(String... fundNames);

    boolean addStocks(@NonNull String fundName, @NonNull Stock... stocks);
}
