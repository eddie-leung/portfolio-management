package com.example.geektrust.io.request.handler;

import com.example.geektrust.io.UserOutput;
import com.example.geektrust.io.request.Request;
import com.example.geektrust.service.PortfolioManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CurrentPortfolioRequestHandlerTest {

    @Mock
    private PortfolioManager portfolioManager;

    @Test
    @DisplayName("should call PortfolioManager to assign current portfolio")
    void shouldCallPortfolioManagerToAssignCurrentPortfolio() {
        Request request = Request.of("CURRENT_PORTFOLIO", "Fund 1", "Fund 2", "Fund 3");
        CurrentPortfolioRequestHandler handler = new CurrentPortfolioRequestHandler(portfolioManager);
        givenFundsExist(true);

        handler.handle(request);

        verify(portfolioManager).currentPortfolio("Fund 1", "Fund 2", "Fund 3");
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when current portfolio is requested for non-existing funds")
    void shouldThrowIllegalArgumentExceptionWhenCurrentPortfolioIsRequestedForNonExistingFunds() {
        Request request = Request.of("CURRENT_PORTFOLIO", "Fund 1", "Fund 2", "Fund 3");
        CurrentPortfolioRequestHandler handler = new CurrentPortfolioRequestHandler(portfolioManager);
        givenFundsExist(false);

        assertThrows(IllegalArgumentException.class, () -> handler.handle(request));
    }

    private void givenFundsExist(boolean doExist) {
        when(portfolioManager.containAllFunds(any(String[].class))).thenReturn(doExist);
    }
}