package com.example.geektrust.repository;

import com.example.geektrust.entity.FundsEntity;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import com.example.geektrust.utils.DataLoader;
import com.example.geektrust.utils.FundOverlappingCalculatorImpl;
import lombok.NonNull;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class FundRepositoryInMemoryImpl implements FundRepository {

    private static final String DEFAULT_DATA_FILE_PATH = "data/data.json";

    private Map<String, Fund> funds;

    public FundRepositoryInMemoryImpl(DataLoader dataLoader) {
        FundsEntity fundsEntity = dataLoader.loadData(DEFAULT_DATA_FILE_PATH, FundsEntity.class);

        funds = new HashMap<>();
        Arrays.stream(fundsEntity.funds()).forEach(fundEntity -> {
            Set<Stock> stocks = Arrays.stream(fundEntity.stocks()).map(Stock::new).collect(Collectors.toSet());
            funds.put(fundEntity.name(), new Fund(fundEntity.name(), stocks, FundOverlappingCalculatorImpl.getInstance()));
        });
    }

    @Override
    public Set<Fund> getFundsByNames(String... fundNames) {
        Set<String> names = Set.of(fundNames);
        return names.stream()
                .map(name -> funds.get(name))
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean addStocks(@NonNull String fundName, @NonNull Stock... stocks) {
        Fund fund = funds.get(fundName);
        return fund.addStocks(stocks);
    }
}
