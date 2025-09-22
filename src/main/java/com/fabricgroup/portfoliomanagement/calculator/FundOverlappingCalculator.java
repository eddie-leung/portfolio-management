package com.fabricgroup.portfoliomanagement.calculator;

import com.fabricgroup.portfoliomanagement.model.Stock;
import lombok.NonNull;

import java.math.BigDecimal;
import java.util.Set;

public interface FundOverlappingCalculator {

    BigDecimal calculateOverlappingStock(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2);
}
