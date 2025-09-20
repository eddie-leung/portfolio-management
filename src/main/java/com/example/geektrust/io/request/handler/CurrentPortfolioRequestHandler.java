package com.example.geektrust.io.request.handler;

import com.example.geektrust.io.request.Request;
import com.example.geektrust.service.PortfolioManager;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CurrentPortfolioRequestHandler implements RequestHandler {

    private final PortfolioManager portfolioManager;

    @Override
    public void handle(@NonNull Request request) {
        String[] fundNames = request.getParameters();

        if (!portfolioManager.containAllFunds(fundNames)) {
            throw new IllegalArgumentException("FUND_NOT_FOUND");
        }

        portfolioManager.currentPortfolio(request.getParameters());
    }
}
