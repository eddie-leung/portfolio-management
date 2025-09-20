package com.example.geektrust.io.request;

import com.example.geektrust.service.PortfolioManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class AddStockRequestHandler implements RequestHandler {

    @Autowired
    private PortfolioManager portfolioManager;

    @Override
    public void handle(Request request) {
        String[] parameters = request.getParameters();
        portfolioManager.addStock(parameters[0], Arrays.copyOfRange(parameters, 1, parameters.length));
    }
}
