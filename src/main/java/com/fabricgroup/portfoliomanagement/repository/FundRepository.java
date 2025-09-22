package com.fabricgroup.portfoliomanagement.repository;

import com.fabricgroup.portfoliomanagement.model.Fund;
import com.fabricgroup.portfoliomanagement.model.Stock;
import lombok.NonNull;

import java.util.SequencedSet;

public interface FundRepository {

    SequencedSet<Fund> getFundsByNames(String... fundNames);

    boolean containAllFunds(String... fundNames);

    boolean addStocks(@NonNull String fundName, @NonNull Stock... stocks);
}
