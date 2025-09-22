package com.example.geektrust.service;

import com.example.geektrust.calculator.FundOverlappingCalculatorImpl;
import com.example.geektrust.model.CalculateOverlappingStockOutcome;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import com.example.geektrust.repository.FundRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PortfolioManagerImplTest {

    @Mock
    private FundRepository fundRepository;

    private PortfolioManagerImpl portfolioManager;

    private MathContext mathContext = new MathContext(4, RoundingMode.HALF_UP);

    private final Fund fund1 = new Fund("Fund 1", Set.of(new Stock("STOCK_1"), new Stock("STOCK_2"), new Stock("STOCK_3")));
    private final Fund fund2 = new Fund("Fund 2", Set.of(new Stock("STOCK_3"), new Stock("STOCK_4")));
    private final Fund fund3 = new Fund("Fund 3", Set.of(new Stock("STOCK_1"), new Stock("STOCK_5")));
    private final Fund fund4 = new Fund("Fund 4", Set.of(new Stock("STOCK_5"), new Stock("STOCK_2"),  new Stock("STOCK_3")));
    private final Fund fund5 = new Fund("Fund 5", Set.of(new Stock("STOCK_1"), new Stock("STOCK_2")));

    @BeforeEach
    void setUp() {
        portfolioManager = new PortfolioManagerImpl(fundRepository, new FundOverlappingCalculatorImpl());
    }

    @Nested
    @DisplayName("Calculate Overlapping Stocks Operations")
    class CalculateOverlappingStocksTest {

        @Test
        @DisplayName("should calculate overlapping stocks between two funds")
        void shouldCalculateOverlappingStocksBetweenTwoFunds() {

            when(fundRepository.getFundsByNames(fund1.getName(), fund2.getName()))
                    .thenReturn(new LinkedHashSet<>(asList(fund1, fund2)));
            when(fundRepository.getFundsByNames(fund3.getName(), fund4.getName(), fund5.getName()))
                    .thenReturn(new LinkedHashSet<>(asList(fund3, fund4, fund5)));

            portfolioManager.currentPortfolio(fund1.getName(), fund2.getName());

            List<CalculateOverlappingStockOutcome> actualResult =
                    portfolioManager.calculateOverlappingStocks(fund3.getName(), fund4.getName(), fund5.getName());

            List<CalculateOverlappingStockOutcome> expectedResult = List.of(
                    new CalculateOverlappingStockOutcome(fund1, fund3, new BigDecimal("0.4000")),
                    new CalculateOverlappingStockOutcome(fund2, fund3, BigDecimal.ZERO),
                    new CalculateOverlappingStockOutcome(fund1, fund4, new BigDecimal("0.6667")),
                    new CalculateOverlappingStockOutcome(fund2, fund4, new BigDecimal("0.4000")),
                    new CalculateOverlappingStockOutcome(fund1, fund5, new BigDecimal("0.8000")),
                    new CalculateOverlappingStockOutcome(fund2, fund5, BigDecimal.ZERO)
            );

            assertEquals(expectedResult, actualResult);
        }
    }

    @Nested
    @DisplayName("Current Portfolio Operations")
    class CurrentPortfolioTest {

        @Test
        @DisplayName("should set portfolio tp given funds")
        void shouldSetPortfolioToGivenFunds() {
            when(fundRepository.getFundsByNames(fund3.getName(), fund4.getName(), fund5.getName()))
                    .thenReturn(new LinkedHashSet<>(asList(fund3, fund4, fund5)));

            portfolioManager.currentPortfolio(fund3.getName(), fund4.getName(), fund5.getName());

            assertIterableEquals(portfolioManager.getPortfolio().getFunds(), List.of(fund3, fund4, fund5));
        }
    }

    @Nested
    @DisplayName("Add Stock Operations")
    class AddStockTest {

        @Test
        @DisplayName("should call fund repository to add stock to the given fund")
        void shouldCallFundRepositoryToAddStockToTheGivenFund() {

            portfolioManager.addStock(fund1.getName(), "Stock 4", "Stock 5");

            verify(fundRepository).addStocks(fund1.getName(), new Stock("Stock 4"), new Stock("Stock 5"));
        }
    }
}