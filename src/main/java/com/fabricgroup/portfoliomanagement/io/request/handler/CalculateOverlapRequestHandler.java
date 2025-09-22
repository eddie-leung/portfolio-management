package com.fabricgroup.portfoliomanagement.io.request.handler;

import com.fabricgroup.portfoliomanagement.io.UserIO;
import com.fabricgroup.portfoliomanagement.io.request.Request;
import com.fabricgroup.portfoliomanagement.model.CalculateOverlappingStockOutcome;
import com.fabricgroup.portfoliomanagement.service.PortfolioManager;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Component;

import java.text.DecimalFormat;
import java.util.List;

import static java.lang.String.format;

@Component
@AllArgsConstructor
public class CalculateOverlapRequestHandler implements RequestHandler {

    private static final String MESSAGE_FORMAT = "%s %s %s";

    private static final DecimalFormat decimalFormat = new DecimalFormat("0.00%");

    private final PortfolioManager portfolioManager;

    private final UserIO userIO;

    @Override
    public void handle(@NonNull Request request) {
        String[] fundNames = request.getParameters();

        if (!portfolioManager.containAllFunds(fundNames)) {
            throw new IllegalArgumentException("FUND_NOT_FOUND");
        }

        List<CalculateOverlappingStockOutcome> outcomes = portfolioManager.calculateOverlappingStocks(fundNames);

        outcomes.forEach(outcome ->
                userIO.displayMessage(formatOutput(outcome)));
    }

    private String formatOutput(CalculateOverlappingStockOutcome outcome) {
        return format(MESSAGE_FORMAT,
                outcome.fundInput().getName(),
                outcome.fundInPortfolio().getName(),
                decimalFormat.format(outcome.overlappingStockValue()));
    }
}
