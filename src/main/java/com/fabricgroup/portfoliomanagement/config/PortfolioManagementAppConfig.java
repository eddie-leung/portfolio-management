package com.fabricgroup.portfoliomanagement.config;

import com.fabricgroup.portfoliomanagement.io.Operation;
import com.fabricgroup.portfoliomanagement.io.request.handler.RequestHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class PortfolioManagementAppConfig {

    @Bean
    public Map<Operation, RequestHandler> requestHandlers(RequestHandler addStockRequestHandler,
                                                          RequestHandler currentPortfolioRequestHandler,
                                                          RequestHandler calculateOverlapRequestHandler) {

        Map<Operation, RequestHandler> requestHandlers = new HashMap<>();

        requestHandlers.put(Operation.ADD_STOCK, addStockRequestHandler);
        requestHandlers.put(Operation.CURRENT_PORTFOLIO, currentPortfolioRequestHandler);
        requestHandlers.put(Operation.CALCULATE_OVERLAP, calculateOverlapRequestHandler);
        requestHandlers.put(Operation.OVERLAP_PERCENTAGE, calculateOverlapRequestHandler);

        return requestHandlers;
    }
}
