package com.fabricgroup.portfoliomanagement;

import com.fabricgroup.portfoliomanagement.io.Operation;
import com.fabricgroup.portfoliomanagement.io.UserIO;
import com.fabricgroup.portfoliomanagement.io.request.Request;
import com.fabricgroup.portfoliomanagement.io.request.handler.RequestHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PortfolioManagementAppTest {

    @Mock
    private UserIO userIO;

    @Mock
    private Map<Operation, RequestHandler> requestHandlers;

    @Mock
    private RequestHandler requestHandler;

    @InjectMocks
    private PortfolioManagementApp portfolioManagementApp;

    @Test
    @DisplayName("should call RequestHandler for each request")
    void shouldCallRequestHandlerForEachRequest() {
        when(userIO.hasMoreRequest()).thenReturn(true, true, true, true, false);
        when(userIO.nextRequest()).thenReturn(Request.of(Operation.CURRENT_PORTFOLIO.name(), "Fund 1", "Fund 2", "Fund 3"));
        when(userIO.nextRequest()).thenReturn(Request.of(Operation.CALCULATE_OVERLAP.name(), "Fund 4"));
        when(userIO.nextRequest()).thenReturn(Request.of(Operation.ADD_STOCK.name(), "Fund 1", "Stock 2", "Stock 3"));
        when(userIO.nextRequest()).thenReturn(Request.of(Operation.OVERLAP_PERCENTAGE.name(), "Fund 1"));
        when(requestHandlers.get(any(Operation.class))).thenReturn(requestHandler);

        portfolioManagementApp.run();

        verify(requestHandlers, times(4)).get(any(Operation.class));
        verify(requestHandler, times(4)).handle(any());
    }

    @Test
    @DisplayName("should throw IllegalArgumentException when request has matching handler")
    void shouldThrowIllegalArgumentExceptionWhenRequestHasMatchingHandler() {
        when(userIO.hasMoreRequest()).thenReturn(true, false);
        when(userIO.nextRequest()).thenReturn(Request.of(Operation.CURRENT_PORTFOLIO.name(), "Fund 1"));
        when(requestHandlers.get(any(Operation.class))).thenReturn(null);

        portfolioManagementApp.run();

        verify(requestHandlers).get(any(Operation.class));
        verify(requestHandler, never()).handle(any());
        verify(userIO).displayMessage("Invalid operation CURRENT_PORTFOLIO");
    }
}