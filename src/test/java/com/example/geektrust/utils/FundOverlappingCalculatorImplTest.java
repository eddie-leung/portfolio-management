package com.example.geektrust.utils;

import com.example.geektrust.calculator.FundOverlappingCalculatorImpl;
import com.example.geektrust.model.Stock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("FundOverlappingCalculator")
class FundOverlappingCalculatorImplTest {

    @Nested
    @DisplayName("calculateOverlappingStock")
    class CalculateOverlappingStockTest {

        @Test
        @DisplayName("returns correct overlapping percentage for funds with same number of stocks and some of them are common")
        void calculateOverlappingStock_withSameNumberOfStocksAndCommonStocks() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"), new Stock("Stock 3"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 2"), new Stock("Stock 3"), new Stock("Stock 4"));

            BigDecimal actualResult = FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(stocks1, stocks2);

            BigDecimal expected = new BigDecimal("0.6667");
            assertEquals(expected, actualResult);
        }

        @Test
        @DisplayName("returns correct overlapping percentage for funds with different number of stocks and some of them are common")
        void calculateOverlappingStock_withDifferentNumberOfStocksAndCommonStocks() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 2"), new Stock("Stock 4"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 2"), new Stock("Stock 3"), new Stock("Stock 4"));

            BigDecimal actualResult = FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(stocks1, stocks2);

            BigDecimal expected = new BigDecimal("0.8000");
            assertEquals(expected, actualResult);
        }

        @Test
        @DisplayName("returns zero when funds have no common stocks")
        void calculateOverlappingStock_noCommonStocks() {
            Set<Stock> stocks1 =  Set.of(new Stock("Stock 1"), new Stock("Stock 2"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 3"), new Stock("Stock 4"));

            BigDecimal actualResult = FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(stocks1, stocks2);

            assertEquals(BigDecimal.ZERO, actualResult);
        }

        @Test
        @DisplayName("throws IllegalArgumentException when first fund is null")
        void calculateOverlappingStock_nullFirstFund() {
            Set<Stock> stocks2 = Set.of(new Stock("Stock 2"));

            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(null, stocks2));
        }

        @Test
        @DisplayName("throws IllegalArgumentException when second fund is null")
        void calculateOverlappingStock_nullSecondFund() {
            Set<Stock> stocks1 = Set.of();

            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(stocks1, null));
        }

        @Test
        @DisplayName("returns zero when both funds are empty")
        void calculateOverlappingStock_emptyFunds() {
            Set<Stock> stocks1 = Set.of();
            Set<Stock> stocks2 = Set.of();

            assertEquals(BigDecimal.ZERO, FundOverlappingCalculatorImpl.getInstance().calculateOverlappingStock(stocks1, stocks2));
        }
    }

    @Nested
    @DisplayName("getTotalNumberOfStocks")
    class GetTotalNumberOfStocksTest {
        @Test
        @DisplayName("returns total number of stocks from both sets")
        void getTotalNumberOfStocks() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"), new Stock("Stock 4"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 2"), new Stock("Stock 3"));

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getTotalNumberOfStocks(stocks1, stocks2);

            assertEquals(5, actualResult);
        }

        @Test
        @DisplayName("returns zero when both sets are empty")
        void getTotalNumberOfStocks_emptySets() {
            Set<Stock> stocks1 = Set.of();
            Set<Stock> stocks2 = Set.of();

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getTotalNumberOfStocks(stocks1, stocks2);

            assertEquals(0, actualResult);
        }

        @Test
        @DisplayName("throws IllegalArgumentException when any set is null")
        void getTotalNumberOfStocks_nullSets() {
            Set<Stock> stocks = Set.of(new Stock("Stock 1"));

            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().getTotalNumberOfStocks(null, stocks));
            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().getTotalNumberOfStocks(stocks, null));
        }
    }
    
    @Nested
    @DisplayName("getNumberOfCommonStocks")
    class GetNumberOfCommonStocksTest {
        @Test
        @DisplayName("returns number of common stocks between two sets")
        void getNumberOfCommonStocks_withOverlappingStocks() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"), new Stock("Stock 3"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 2"), new Stock("Stock 3"), new Stock("Stock 4"), new Stock("Stock 5"));

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks1, stocks2);

            assertEquals(2, actualResult);
        }

        @Test
        @DisplayName("returns zero when no common stocks exist")
        void getNumberOfCommonStocks_noCommonStocks() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"), new Stock("Stock 5"));
            Set<Stock> stocks2 = Set.of(new Stock("Stock 3"), new Stock("Stock 4"));

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks1, stocks2);

            assertEquals(0, actualResult);
        }

        @Test
        @DisplayName("returns zero when both sets are empty")
        void getNumberOfCommonStocks_emptySets() {
            Set<Stock> stocks1 = Set.of();
            Set<Stock> stocks2 = Set.of();

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks1, stocks2);

            assertEquals(0, actualResult);
        }

        @Test
        @DisplayName("returns zero when stock set 1 is empty")
        void getNumberOfCommonStocks_emptySet1() {
            Set<Stock> stocks1 = Set.of();
            Set<Stock> stocks2 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"));

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks1, stocks2);

            assertEquals(0, actualResult);
        }

        @Test
        @DisplayName("returns zero when stock set 2 is empty")
        void getNumberOfCommonStocks_emptySet2() {
            Set<Stock> stocks1 = Set.of(new Stock("Stock 1"), new Stock("Stock 2"));
            Set<Stock> stocks2 = Set.of();

            int actualResult = FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks1, stocks2);

            assertEquals(0, actualResult);
        }

        @Test
        @DisplayName("throws IllegalArgumentException when any set is null")
        void getNumberOfCommonStocks_nullSets() {
            Set<Stock> stocks = Set.of(new Stock("Stock 1"));

            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(null, stocks));
            assertThrows(IllegalArgumentException.class, () ->
                    FundOverlappingCalculatorImpl.getInstance().getNumberOfCommonStocks(stocks, null));
        }
    }
}