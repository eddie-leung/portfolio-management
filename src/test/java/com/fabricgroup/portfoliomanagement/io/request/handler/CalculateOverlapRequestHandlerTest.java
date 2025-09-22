package com.fabricgroup.portfoliomanagement.io.request.handler;

import com.fabricgroup.portfoliomanagement.io.UserIO;
import com.fabricgroup.portfoliomanagement.io.request.Request;
import com.fabricgroup.portfoliomanagement.model.CalculateOverlappingStockOutcome;
import com.fabricgroup.portfoliomanagement.model.Fund;
import com.fabricgroup.portfoliomanagement.service.PortfolioManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CalculateOverlapRequestHandlerTest {

    @Mock
    private PortfolioManager portfolioManager;

    @Mock
    private UserIO userIO;

    @Test
    @DisplayName("should calculate and display overlapping percentage when there is a single fund in portfolio")
    void shouldCalculateOverlappingPercentageWithTheGivenParametersForSingleFundInPortfolio() {
        String inputFundName = "Fund 2";
        CalculateOverlappingStockOutcome outcome = new CalculateOverlappingStockOutcome(new Fund("Fund 1"), new Fund(inputFundName),
                BigDecimal.ONE);

        givenFundExist(true);
        givenOverlappingOutcome(outcome);

        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        handler.handle(Request.of("CALCULATE_OVERLAP", inputFundName));

        verify(portfolioManager).calculateOverlappingStocks(inputFundName);
        verify(userIO).displayMessage(outcome.fundInput().getName() + " " + outcome.fundInPortfolio().getName() + " 100.00%");
    }

    @Test
    @DisplayName("should calculate and display overlapping percentages when there are multiple funds in portfolio")
    void shouldCalculateOverlappingPercentagesWithTheGivenParametersForMultipleFundsInPortfolio() {
        String inputFundName1 = "Fund 4";
        String inputFundName2 = "Fund 5";
        CalculateOverlappingStockOutcome outcome1 = new CalculateOverlappingStockOutcome(new Fund("Fund 1"), new Fund(inputFundName1),
                BigDecimal.valueOf(0.1234));
        CalculateOverlappingStockOutcome outcome2 = new CalculateOverlappingStockOutcome(new Fund("Fund 2"), new Fund(inputFundName1),
                BigDecimal.valueOf(0.2345));
        CalculateOverlappingStockOutcome outcome3 = new CalculateOverlappingStockOutcome(new Fund("Fund 1"), new Fund(inputFundName2),
                BigDecimal.valueOf(0.3456));
        CalculateOverlappingStockOutcome outcome4 = new CalculateOverlappingStockOutcome(new Fund("Fund 2"), new Fund(inputFundName2),
                BigDecimal.valueOf(0.4567));

        givenFundsExist(true);
        givenOverlappingOutcomes(outcome1, outcome2, outcome3, outcome4);

        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        handler.handle(Request.of("CALCULATE_OVERLAP", inputFundName1, inputFundName2));

        verify(portfolioManager).calculateOverlappingStocks(inputFundName1, inputFundName2);
        verify(userIO).displayMessage(outcome1.fundInput().getName() + " " + outcome1.fundInPortfolio().getName() + " 12.34%");
        verify(userIO).displayMessage(outcome2.fundInput().getName() + " " + outcome2.fundInPortfolio().getName() + " 23.45%");
        verify(userIO).displayMessage(outcome3.fundInput().getName() + " " + outcome3.fundInPortfolio().getName() + " 34.56%");
        verify(userIO).displayMessage(outcome4.fundInput().getName() + " " + outcome4.fundInPortfolio().getName() + " 45.67%");
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when calculating overlapping percentage for a non-existing fund")
    void shouldThrowIllegalArgumentExceptionWhenCalculatingOverlapForANonExistingFund() {
        givenFundExist(false);
        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        assertThrows(IllegalArgumentException.class,
                () -> handler.handle(Request.of("CALCULATE_OVERLAP", "Fund 1")));

        verify(portfolioManager, never()).calculateOverlappingStocks(anyString());
    }

    private void givenFundExist(boolean doesExist) {
        when(portfolioManager.containAllFunds(anyString())).thenReturn(doesExist);
    }

    private void givenFundsExist(boolean doExist) {
        when(portfolioManager.containAllFunds(any(String[].class))).thenReturn(doExist);
    }

    private void givenOverlappingOutcome(CalculateOverlappingStockOutcome calculateOverlappingStockOutcome) {
        when(portfolioManager.calculateOverlappingStocks(anyString())).thenReturn(List.of(calculateOverlappingStockOutcome));
    }

    private void givenOverlappingOutcomes(CalculateOverlappingStockOutcome... calculateOverlappingStockOutcomes) {
        when(portfolioManager.calculateOverlappingStocks(any(String[].class))).thenReturn(List.of(calculateOverlappingStockOutcomes));
    }
}