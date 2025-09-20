package com.example.geektrust.io.request.handler;

import com.example.geektrust.io.UserIO;
import com.example.geektrust.io.request.Request;
import com.example.geektrust.model.CalculateOverlappingStockOutcome;
import com.example.geektrust.model.Fund;
import com.example.geektrust.service.PortfolioManager;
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

        givenFundExist();
        givenOverlappingOutcome(outcome);

        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        handler.handle(Request.of(new String[] {"CALCULATE_OVERLAP", inputFundName}));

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

        givenFundsExist();
        givenOverlappingOutcomes(outcome1, outcome2, outcome3, outcome4);

        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        handler.handle(Request.of(new String[] {"CALCULATE_OVERLAP", inputFundName1, inputFundName2}));

        verify(portfolioManager).calculateOverlappingStocks(inputFundName1, inputFundName2);
        verify(userIO).displayMessage(outcome1.fundInput().getName() + " " + outcome1.fundInPortfolio().getName() + " 12.34%");
        verify(userIO).displayMessage(outcome2.fundInput().getName() + " " + outcome2.fundInPortfolio().getName() + " 23.45%");
        verify(userIO).displayMessage(outcome3.fundInput().getName() + " " + outcome3.fundInPortfolio().getName() + " 34.56%");
        verify(userIO).displayMessage(outcome4.fundInput().getName() + " " + outcome4.fundInPortfolio().getName() + " 45.67%");
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when calculating overlapping percentage for a non-existing fund")
    void shouldThrowIllegalArgumentExceptionWhenCalculatingOverlapForANonExistingFund() {
        givenFundNotExist();
        CalculateOverlapRequestHandler handler = new CalculateOverlapRequestHandler(portfolioManager, userIO);

        assertThrows(IllegalArgumentException.class, () -> handler.handle(Request.of(new String[] {"CALCULATE_OVERLAP", "Fund 1"})));

        verify(portfolioManager, never()).calculateOverlappingStocks(anyString());
    }

    private void givenFundExist() {
        when(portfolioManager.containAllFunds(anyString())).thenReturn(true);
    }

    private void givenFundsExist() {
        when(portfolioManager.containAllFunds(any(String[].class))).thenReturn(true);
    }

    private void givenOverlappingOutcome(CalculateOverlappingStockOutcome calculateOverlappingStockOutcome) {
        when(portfolioManager.calculateOverlappingStocks(anyString())).thenReturn(List.of(calculateOverlappingStockOutcome));
    }

    private void givenOverlappingOutcomes(CalculateOverlappingStockOutcome... calculateOverlappingStockOutcomes) {
        when(portfolioManager.calculateOverlappingStocks(any(String[].class))).thenReturn(List.of(calculateOverlappingStockOutcomes));
    }

    private void givenFundNotExist() {
        when(portfolioManager.containAllFunds(anyString())).thenReturn(false);
    }
}