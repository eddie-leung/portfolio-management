package com.example.geektrust.model;

import com.example.geektrust.calculator.FundOverlappingCalculatorImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Portfolio")
class PortfolioTest {

    @Nested
    @DisplayName("addFund")
    class AddFundTest {

        @Test
        @DisplayName("should successfully add a single fund")
        void shouldSuccessfullyAddSingleFund() {
            Portfolio portfolio = new Portfolio();
            Fund fund = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());
            SequencedSet<Fund> funds = new LinkedHashSet<>();
            funds.add(fund);

            portfolio.setFunds(funds);

            assertEquals(1, portfolio.getFunds().size());
            assertTrue(portfolio.getFunds().contains(fund));
        }

        @Test
        @DisplayName("should successfully add multiple funds")
        void shouldSuccessfullyAddMultipleMultipleFunds() {
            Portfolio portfolio = new Portfolio();
            Fund fund1 = new Fund("Fund 1", FundOverlappingCalculatorImpl.getInstance());
            Fund fund2 = new Fund("Fund 2", FundOverlappingCalculatorImpl.getInstance());
            SequencedSet<Fund> funds = new LinkedHashSet<>();
            funds.add(fund1);
            funds.add(fund2);

            portfolio.setFunds(funds);

            assertEquals(2, portfolio.getFunds().size());
            assertTrue(portfolio.getFunds().containsAll(List.of(fund1, fund2)));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when adding null as fund")
        void shouldThrowExceptionWhenInvestingNullFund() {
            Portfolio portfolio = new Portfolio();

            assertThrows(IllegalArgumentException.class, () -> portfolio.setFunds(null));
        }
    }

    @Nested
    @DisplayName("getFunds")
    class GetFundsTest {

        @Nested
        @DisplayName("when funds are present")
        class WhenFundsPresent {

            @Test
            @DisplayName("should return all elements in the same order")
            void shouldReturnAllElements() {
                Portfolio portfolio = new Portfolio();
                Fund fund1 = new Fund("FUND1", FundOverlappingCalculatorImpl.getInstance());
                Fund fund2 = new Fund("FUND2", FundOverlappingCalculatorImpl.getInstance());
                Fund fund3 = new Fund("FUND3", FundOverlappingCalculatorImpl.getInstance());
                SequencedSet<Fund> funds = new LinkedHashSet<>();
                funds.add(fund1);
                funds.add(fund2);
                funds.add(fund3);
                portfolio.setFunds(funds);

                SequencedSet<Fund> actualResult = portfolio.getFunds();

                assertIterableEquals(List.of(fund1, fund2, fund3), actualResult);
            }

            @Test
            @DisplayName("should return an empty set when there is no element")
            void shouldReturnEmptySet() {
                Portfolio portfolio = new Portfolio();

                SequencedSet<Fund> result = portfolio.getFunds();

                assertTrue(result.isEmpty());
            }
        }
    }
}