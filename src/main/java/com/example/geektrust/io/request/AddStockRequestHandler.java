package com.example.geektrust.io.request;

import com.example.geektrust.service.PortfolioManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@AllArgsConstructor
public class AddStockRequestHandler implements RequestHandler {

    private final PortfolioManager portfolioManager;

    @Override
    public void handle(Request request) {
        String[] parameters = request.parameters();
        portfolioManager.addStock(parameters[0], Arrays.copyOfRange(parameters, 1, parameters.length));
    }
}
