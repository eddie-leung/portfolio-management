package com.example.geektrust.model;

import com.example.geektrust.calculator.FundOverlappingCalculator;
import lombok.NonNull;
import lombok.Value;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Value
public class Fund {

    public static final int DEFAULT_OVERLAPPING_PERCENTAGE_DECIMAL_PLACES = 2;

    String name;
    Set<Stock> stocks;
    FundOverlappingCalculator calculator;

    public Fund(@NonNull String name, @NonNull FundOverlappingCalculator calculator) {
        this.name = name;
        this.stocks = new HashSet<>();
        this.calculator = calculator;
    }

    public Fund(@NonNull String name, @NonNull Set<Stock> stocks, @NonNull FundOverlappingCalculator calculator) {
        this(name, calculator);
        this.stocks.addAll(stocks);
    }

    public boolean addStocks(@NonNull Stock... stocks) {
        return this.stocks.addAll(List.of(stocks));
    }

    public BigDecimal calculateOverlappingStock(@NonNull Fund fund) {
        return calculator.calculateOverlappingStock(this.getStocks(), fund.getStocks());
    }
}
