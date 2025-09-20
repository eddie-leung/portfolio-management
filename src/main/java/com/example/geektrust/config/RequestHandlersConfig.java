package com.example.geektrust.config;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.request.RequestHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class RequestHandlersConfig {

//    @Autowired
//    private FundOverlappingCalculator fundOverlappingCalculator;

    @Autowired
    private RequestHandler addStockRequestHandler;

    @Autowired
    private RequestHandler currentPortfolioRequestHandler;

    @Autowired
    private RequestHandler calculateOverlapRequestHandler;

    @Autowired
    private RequestHandler overlapPercentageRequestHandler;

    @Bean
    public Map<Operation, RequestHandler> requestHandlers() {
        Map<Operation, RequestHandler> requestHandlers = new HashMap<>();

        requestHandlers.put(Operation.ADD_STOCK, addStockRequestHandler);
        requestHandlers.put(Operation.CURRENT_PORTFOLIO, currentPortfolioRequestHandler);
        requestHandlers.put(Operation.CALCULATE_OVERLAP, calculateOverlapRequestHandler);
        requestHandlers.put(Operation.OVERLAP_PERCENTAGE, overlapPercentageRequestHandler);

        return requestHandlers;
    }
}
