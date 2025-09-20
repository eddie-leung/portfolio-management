package com.example.geektrust.calculator;

import com.example.geektrust.model.Stock;
import lombok.NonNull;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Set;

@Component
public class FundOverlappingCalculatorImpl implements FundOverlappingCalculator {

    private static final int DEFAULT_OVERLAPPING_PERCENTAGE_DECIMAL_PLACES = 4;

    private static final FundOverlappingCalculator INSTANCE = new FundOverlappingCalculatorImpl();

    private FundOverlappingCalculatorImpl() {}

    public BigDecimal calculateOverlappingStock(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2) {
        if (stocks1.isEmpty() || stocks2.isEmpty()) {
            return BigDecimal.ZERO;
        }

        int numberOfCommonStocks = getNumberOfCommonStocks(stocks1, stocks2);

        return numberOfCommonStocks == 0 ?
                BigDecimal.ZERO :
                BigDecimal.valueOf(2)
                    .multiply(BigDecimal.valueOf(numberOfCommonStocks))
                    .divide(BigDecimal.valueOf(getTotalNumberOfStocks(stocks1, stocks2)), DEFAULT_OVERLAPPING_PERCENTAGE_DECIMAL_PLACES, RoundingMode.HALF_UP);
    }

    public int getTotalNumberOfStocks(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2) {
        return stocks1.size() + stocks2.size();
    }

    public int getNumberOfCommonStocks(@NonNull Set<Stock> stocks1, @NonNull Set<Stock> stocks2) {
        return stocks1.stream().reduce(0,
                (totalNumberOfCommonStocks, stock) ->
                        stocks2.stream().anyMatch(stock::isOverlapping) ? ++ totalNumberOfCommonStocks : totalNumberOfCommonStocks,
                Integer::sum);
    }

    public static FundOverlappingCalculator getInstance() {
        return INSTANCE;
    }
}
