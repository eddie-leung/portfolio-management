package com.fabricgroup.portfoliomanagement.io.request.handler;

import com.fabricgroup.portfoliomanagement.io.UserOutput;
import com.fabricgroup.portfoliomanagement.io.request.Request;
import com.fabricgroup.portfoliomanagement.service.PortfolioManager;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@AllArgsConstructor
public class AddStockRequestHandler implements RequestHandler {

    private final PortfolioManager portfolioManager;

    @Override
    public void handle(@NonNull Request request) {
        String[] parameters = request.getParameters();
        String fundName = parameters[0];
        String[] stockNames = Arrays.copyOfRange(parameters, 1, parameters.length);

        if (!portfolioManager.containAllFunds(fundName)) {
            throw new IllegalArgumentException(UserOutput.FUND_NOT_FOUND.getText());
        }

        portfolioManager.addStock(fundName, stockNames);
    }
}
