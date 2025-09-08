package com.example.geektrust.model;

import com.example.geektrust.utils.FundOverlappingCalculatorImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Investor")
class InvestorTest {

    @Nested
    @DisplayName("invest")
    class InvestTest {

        @Test
        @DisplayName("should successfully invest in single mutual fund")
        void shouldInvestInSingleMutualFund() {
            Set<MutualFund> funds = new HashSet<>();
            Investor investor = new Investor(funds);
            MutualFund fund = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());

            assertTrue(investor.invest(fund));
            assertEquals(1, investor.getFunds().size());
            assertTrue(investor.getFunds().contains(fund));
        }

        @Test
        @DisplayName("should successfully invest in multiple mutual funds")
        void shouldInvestInMultipleMutualFunds() {
            Set<MutualFund> funds = new HashSet<>();
            Investor investor = new Investor(funds);
            MutualFund fund1 = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());
            MutualFund fund2 = new Fund("Fund 2", FundOverlappingCalculatorImpl.getInstance());

            assertTrue(investor.invest(fund1, fund2));
            assertEquals(2, investor.getFunds().size());
            assertTrue(investor.getFunds().containsAll(List.of(fund1, fund2)));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when investing null fund")
        void shouldThrowExceptionWhenInvestingNullFund() {
            Set<MutualFund> funds = new HashSet<>();
            Investor investor = new Investor(funds);

            assertThrows(IllegalArgumentException.class, () -> investor.invest(null));
        }
    }

    @Nested
    @DisplayName("getFunds")
    class GetFundsTest {

        @Test
        @DisplayName("should return cloned funds")
        void shouldReturnClonedFunds() {
            Set<MutualFund> funds = new HashSet<>();
            MutualFund fund = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());
            funds.add(fund);
            Investor investor = new Investor(funds);

            Set<MutualFund> returnedFunds = investor.getFunds();

            assertNotSame(funds, returnedFunds);
            assertEquals(funds.size(), returnedFunds.size());
        }

        @Test
        @DisplayName("should return unmodifiable set")
        void shouldReturnUnmodifiableSet() {
            Set<MutualFund> funds = new HashSet<>();
            MutualFund fund = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());
            funds.add(fund);
            Investor investor = new Investor(funds);

            Set<MutualFund> returnedFunds = investor.getFunds();

            assertThrows(UnsupportedOperationException.class, () -> returnedFunds.add(fund));
        }

        @Test
        @DisplayName("should return empty set when no funds")
        void shouldReturnEmptySetWhenNoFunds() {
            Set<MutualFund> funds = new HashSet<>();
            Investor investor = new Investor(funds);

            Set<MutualFund> returnedFunds = investor.getFunds();

            assertTrue(returnedFunds.isEmpty());
        }
    }
}