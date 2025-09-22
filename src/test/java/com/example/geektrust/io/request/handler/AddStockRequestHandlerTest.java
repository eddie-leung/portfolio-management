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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@DisplayName("AddStockRequestHandler")
@ExtendWith(MockitoExtension.class)
class AddStockRequestHandlerTest {

    @Mock
    private PortfolioManager portfolioManager;

    @Test
    @DisplayName("should call PortfolioManager to add stocks with the given parameters")
    void shouldCallPortfolioManagerToAddStocksWithTheGivenParameters() {
        givenFundExist();
        AddStockRequestHandler handler = new AddStockRequestHandler(portfolioManager);

        handler.handle(Request.of(new String[] {"ADD_STOCK", "Test Fund", "Test Stock 1", "Test Stock 2"}));

        verify(portfolioManager).addStock("Test Fund","Test Stock 1", "Test Stock 2");
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when adding stocks to a non-existing fund")
    void shouldThrowIllegalArgumentExceptionWhenAddingStocksToANonExistingFund() {
        givenFundNotExist();
        AddStockRequestHandler handler = new AddStockRequestHandler(portfolioManager);

        assertThrows(IllegalArgumentException.class,
                () -> handler.handle(Request.of("ADD_STOCK", "Test Fund", "Test Stock 1", "Test Stock 2")));

        verify(portfolioManager, never()).addStock(anyString(), any(String[].class));
    }

    private void givenFundExist() {
        when(portfolioManager.containAllFunds(anyString())).thenReturn(true);
    }

    private void givenFundNotExist() {
        when(portfolioManager.containAllFunds(anyString())).thenReturn(false);
    }
}