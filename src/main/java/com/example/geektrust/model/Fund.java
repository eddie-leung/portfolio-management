package com.example.geektrust.model;

import com.example.geektrust.utils.FundOverlappingCalculator;
import lombok.NonNull;
import lombok.Value;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Value
public class Fund implements MutualFund, Cloneable {

    public static final int DEFAULT_OVERLAPPING_PERCENTAGE_DECIMAL_PLACES = 2;

    private String name;
    private Set<Stock> stocks;
    private FundOverlappingCalculator calculator;

    public Fund(@NonNull String name, @NonNull FundOverlappingCalculator calculator) {
        this.name = name;
        this.stocks = new HashSet<>();
        this.calculator = calculator;
    }

    public Fund(@NonNull String name, @NonNull Set<Stock> stocks, @NonNull FundOverlappingCalculator calculator) {
        this(name, calculator);
        this.stocks.addAll(stocks);
    }

    public Set<Stock> getStocks() {
        return stocks.stream()
                .map(Stock::clone)
                .collect(Collectors.toUnmodifiableSet());
    }

    @Override
    public boolean addStocks(@NonNull Stock... stocks) {
        return this.stocks.addAll(List.of(stocks));
    }

    @Override
    public BigDecimal calculateOverlappingStock(@NonNull MutualFund mutualFund) {
        return calculator.calculateOverlappingStock(this.getStocks(), mutualFund.getStocks());
    }

    @Override
    public Fund clone() {
        return new Fund(this.getName(), this.getStocks(), this.getCalculator());
    }
}
