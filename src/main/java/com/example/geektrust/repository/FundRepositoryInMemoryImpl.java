package com.example.geektrust.repository;

import com.example.geektrust.calculator.FundOverlappingCalculator;
import com.example.geektrust.entity.FundsEntity;
import com.example.geektrust.io.UserOutput;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import com.example.geektrust.utils.DataLoader;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class FundRepositoryInMemoryImpl implements FundRepository {

    private final DataLoader dataLoader;

    private final FundOverlappingCalculator fundOverlappingCalculator;

    private final Map<String, Fund> funds;

    public FundRepositoryInMemoryImpl(DataLoader dataLoader,
                                      FundOverlappingCalculator fundOverlappingCalculator,
                                      @Value("${fund.data.file.path}") String fundDataFilePath) {
        this.dataLoader = dataLoader;
        this.fundOverlappingCalculator = fundOverlappingCalculator;

        funds = init(fundDataFilePath);
    }

    private Map<String, Fund> init(String filePath) {
        if (!Files.exists(Path.of(filePath))) {
            return new HashMap<>();
        }

        FundsEntity fundsEntity = dataLoader.loadData(filePath, FundsEntity.class);

        return Arrays.stream(fundsEntity.funds()).map(fundEntity -> {
            Set<Stock> stocks = Arrays.stream(fundEntity.stocks()).map(Stock::new).collect(Collectors.toSet());
            return Map.entry(fundEntity.name(), new Fund(fundEntity.name(), stocks, fundOverlappingCalculator));
        }).collect(Collectors.toMap(Entry::getKey, Entry::getValue));
    }

    @Override
    public LinkedHashSet<Fund> getFundsByNames(String... fundNames) {
        Set<String> names = new LinkedHashSet<>(Arrays.asList(fundNames));
        return names.stream()
                .map(funds::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Override
    public boolean containAllFunds(String... fundNames) {
        return funds.keySet().containsAll(List.of(fundNames));
    }

    @Override
    public boolean addStocks(@NonNull String fundName, @NonNull Stock... stocks) {
        Fund fund = funds.get(fundName);
        if (fund == null) {
            throw new IllegalArgumentException(UserOutput.FUND_NOT_FOUND.getText());
        }
        return fund.addStocks(stocks);
    }
}
