package com.fabricgroup.portfoliomanagement.model;

import com.fabricgroup.portfoliomanagement.calculator.FundOverlappingCalculator;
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

    public Fund(@NonNull String name) {
        this.name = name;
        this.stocks = new HashSet<>();
    }

    public Fund(@NonNull String name, @NonNull Set<Stock> stocks) {
        this(name);
        this.stocks.addAll(stocks);
    }

    public boolean addStocks(@NonNull Stock... stocks) {
        return this.stocks.addAll(List.of(stocks));
    }

    public BigDecimal calculateOverlappingStock(@NonNull Fund fund, @NonNull FundOverlappingCalculator calculator) {
        return calculator.calculateOverlappingStock(this.getStocks(), fund.getStocks());
    }
}
