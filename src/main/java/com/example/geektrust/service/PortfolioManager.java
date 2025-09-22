package com.example.geektrust.service;

import com.example.geektrust.model.CalculateOverlappingStockOutcome;
import com.example.geektrust.model.Portfolio;

import java.util.List;

public interface PortfolioManager {
    void addStock(String fundName, String... stockNames);

    void currentPortfolio(String... fundNames);

    List<CalculateOverlappingStockOutcome> calculateOverlappingStocks(String... fundNames);

    boolean containAllFunds(String... fundNames);

    Portfolio getPortfolio();
}
