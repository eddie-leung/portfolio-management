package com.example.geektrust.io.request;

import com.example.geektrust.service.PortfolioManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CurrentPortfolioRequestHandler implements RequestHandler {

    private final PortfolioManager portfolioManager;

    @Override
    public void handle(Request request) {
        String[] fundNames = request.parameters();

        if (!portfolioManager.containAllFunds(fundNames)) {
            throw new IllegalArgumentException("FUND_NOT_FOUND");
        }

        portfolioManager.currentPortfolio(request.parameters());
    }
}
