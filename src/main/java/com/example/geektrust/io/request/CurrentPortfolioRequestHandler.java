package com.example.geektrust.io.request;

import com.example.geektrust.service.PortfolioManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CurrentPortfolioRequestHandler implements RequestHandler {

    @Autowired
    private PortfolioManager portfolioManager;

    @Override
    public void handle(Request request) {
        String[] fundNames = request.getParameters();

        if (!portfolioManager.containAllFunds(fundNames)) {
            throw new IllegalArgumentException("FUND_NOT_FOUND");
        }

        portfolioManager.currentPortfolio(request.getParameters());
    }
}
