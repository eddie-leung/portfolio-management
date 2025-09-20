package com.example.geektrust.calculator;

import com.example.geektrust.model.Stock;
import lombok.NonNull;

import java.math.BigDecimal;
import java.util.Set;

public interface FundOverlappingCalculator {

    BigDecimal calculateOverlappingStock(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2);

    int getTotalNumberOfStocks(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2);

    int getNumberOfCommonStocks(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2);
}
