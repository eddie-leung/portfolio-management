package com.example.geektrust.model;

import com.example.geektrust.utils.FundOverlappingCalculatorImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Fund")
class FundTest {

    @Nested
    @DisplayName("constructors")
    class ConstructorsTest {

        @Test
        @DisplayName("Return Fund object when input is valid with stocks")
        void constructor_returnsFundObjectWhenInputIsValidWithStocks() {
            Fund fund = new Fund("Test Fund 1", Set.of(new Stock("Test Stock 1")), FundOverlappingCalculatorImpl.getInstance());
            assertEquals("Test Fund 1", fund.getName());
            assertEquals(Set.of(new Stock("Test Stock 1")), fund.getStocks());
        }

        @Test
        @DisplayName("Return Fund object when input is valid without passing stocks")
        void constructor_returnsFundObjectWhenInputIsValidWithoutPassingStocks() {
            Fund fund = new Fund("Test Fund 1", FundOverlappingCalculatorImpl.getInstance());
            assertEquals("Test Fund 1", fund.getName());
            assertTrue(fund.getStocks().isEmpty());
        }

        @Test
        @DisplayName("Throws IllegalArgumentException when name is null")
        void constructor_oneArg_nullName_throwsIllegalArgumentException() {
            assertThrows(IllegalArgumentException.class, () -> new Fund(null, FundOverlappingCalculatorImpl.getInstance()));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException when name is null")
        void constructor_twoArgs_nullName_throwsIllegalArgumentException() {
            assertThrows(IllegalArgumentException.class, () -> new Fund(null, Set.of(), FundOverlappingCalculatorImpl.getInstance()));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException when stocks is null")
        void constructor_twoArgs_nullStocks_throwsIllegalArgumentException() {
            assertThrows(IllegalArgumentException.class, () -> new Fund("Test Fund 1", null));
        }
    }

    @Nested
    @DisplayName("getStocks")
    class GetStocksTest {

        @Test
        @DisplayName("returns unmodifiable copy of stocks")
        void getStocks_returnsUnmodifiableCopy() {
            Fund fund = new Fund("Test Fund 1", Set.of(new Stock("Test Stock 1")), FundOverlappingCalculatorImpl.getInstance());
            assertThrows(UnsupportedOperationException.class, () -> fund.getStocks().add(new Stock("Test Stock 2")));
        }

        @Test
        @DisplayName("returns exact copy of added stocks")
        void getStocks_returnsExactCopy() {
            Set<Stock> stocks = Set.of(new Stock("Test Stock 1"), new Stock("Test Stock 2"));
            Fund fund = new Fund("Test Fund 1", stocks, FundOverlappingCalculatorImpl.getInstance());
            assertEquals(stocks, fund.getStocks());
        }

        @Test
        @DisplayName("returns empty set when no stocks added")
        void getStocks_returnsEmptySetWhenNoStocksAdded() {
            Fund fund = new Fund("Test Fund 1", FundOverlappingCalculatorImpl.getInstance());
            assertTrue(fund.getStocks().isEmpty());
        }
    }

    @Nested
    @DisplayName("addStocks")
    class AddStocksTest {

        @Test
        @DisplayName("adds unique stocks and returns true when set changes")
        void addsUnique_returnsTrue() {
            Fund fund = new Fund("Test Fund 1", FundOverlappingCalculatorImpl.getInstance());
            boolean changed = fund.addStocks(new Stock("Test Stock 1"), new Stock("Test Stock 2"));
            assertTrue(changed);
            assertEquals(Set.of(new Stock("Test Stock 1"), new Stock("Test Stock 2")), fund.getStocks());
        }

        @Test
        @DisplayName("adding only duplicates returns false")
        void addingDuplicates_returnsFalse() {
            Fund fund = new Fund("Test Fund 1", Set.of(new Stock("Test Stock 1")), FundOverlappingCalculatorImpl.getInstance());
            boolean changed = fund.addStocks(new Stock("Test Stock 1"));
            assertFalse(changed);
            assertEquals(Set.of(new Stock("Test Stock 1")), fund.getStocks());
        }

        @Test
        @DisplayName("throws IllegalArgumentException when add null to stocks")
        void nullVararg_throwsIllegalArgumentException() {
            Fund fund = new Fund("Test Fund 1", FundOverlappingCalculatorImpl.getInstance());
            assertThrows(IllegalArgumentException.class, () -> fund.addStocks(null));
        }
    }

    @Nested
    @DisplayName("calculateOverlappingStock")
    class CalculateOverlappingStockTest {

        @Test
        @DisplayName("returns 0 when no stocks overlap")
        void noOverlap_returnsZero() {
            Fund fund1 = new Fund("Test Fund 1", Set.of(new Stock("Stock 1"), new Stock("Stock 2")), FundOverlappingCalculatorImpl.getInstance());
            Fund fund2 = new Fund("Test Fund 2", Set.of(new Stock("Stock 3"), new Stock("Stock 4")), FundOverlappingCalculatorImpl.getInstance());

            assertEquals(BigDecimal.ZERO, fund1.calculateOverlappingStock(fund2));
        }

        @Test
        @DisplayName("returns 0.5000 when half of stocks overlap")
        void partialOverlap_returnsFiftyPercent() {
            Fund fund1 = new Fund("Test Fund 1", Set.of(new Stock("Stock 1"), new Stock("Stock 2")), FundOverlappingCalculatorImpl.getInstance());
            Fund fund2 = new Fund("Test Fund 2", Set.of(new Stock("Stock 1"), new Stock("Stock 3")), FundOverlappingCalculatorImpl.getInstance());

            assertEquals(new BigDecimal("0.5000"), fund1.calculateOverlappingStock(fund2));
        }

        @Test
        @DisplayName("returns 1 when all stocks overlap")
        void fullOverlap_returnsHundredPercent() {
            Fund fund1 = new Fund("Test Fund 1", Set.of(new Stock("Stock 1"), new Stock("Stock 2")), FundOverlappingCalculatorImpl.getInstance());
            Fund fund2 = new Fund("Test Fund 2", Set.of(new Stock("Stock 1"), new Stock("Stock 2")), FundOverlappingCalculatorImpl.getInstance());

            assertEquals(new BigDecimal("1.0000"), fund1.calculateOverlappingStock(fund2));
        }

        @Test
        @DisplayName("throws IllegalArgumentException when mutualFund is null")
        void nullMutualFund_throwsIllegalArgumentException() {
            Fund fund = new Fund("Test Fund 1", FundOverlappingCalculatorImpl.getInstance());
            assertThrows(IllegalArgumentException.class, () -> fund.calculateOverlappingStock(null));
        }
    }

    @Nested
    @DisplayName("clone")
    class CloneTest {

        @Test
        @DisplayName("clones Fund with stocks correctly")
        void cloneWithStocks_returnsCorrectCopy() {
            Fund original = new Fund("Test Fund", Set.of(new Stock("Stock 1")), FundOverlappingCalculatorImpl.getInstance());
            Fund cloned = original.clone();

            assertEquals(original.getName(), cloned.getName());
            assertEquals(original.getStocks(), cloned.getStocks());
            assertEquals(original.getCalculator(), cloned.getCalculator());
        }

        @Test
        @DisplayName("clones Fund without stocks correctly")
        void cloneWithoutStocks_returnsCorrectCopy() {
            Fund original = new Fund("Test Fund", FundOverlappingCalculatorImpl.getInstance());
            Fund cloned = original.clone();

            assertEquals(original.getName(), cloned.getName());
            assertTrue(cloned.getStocks().isEmpty());
            assertEquals(original.getCalculator(), cloned.getCalculator());
        }

        @Test
        @DisplayName("cloned Fund is independent from original")
        void clonedFund_isIndependentFromOriginal() {
            Fund original = new Fund("Test Fund", Set.of(new Stock("Stock 1")), FundOverlappingCalculatorImpl.getInstance());
            Fund cloned = original.clone();

            cloned.addStocks(new Stock("Stock 2"));

            assertNotEquals(original.getStocks(), cloned.getStocks());
        }
    }
}