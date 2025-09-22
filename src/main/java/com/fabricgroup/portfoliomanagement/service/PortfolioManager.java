package com.fabricgroup.portfoliomanagement.service;

import com.fabricgroup.portfoliomanagement.model.CalculateOverlappingStockOutcome;
import com.fabricgroup.portfoliomanagement.model.Portfolio;

import java.util.List;

public interface PortfolioManager {
    void addStock(String fundName, String... stockNames);

    void currentPortfolio(String... fundNames);

    List<CalculateOverlappingStockOutcome> calculateOverlappingStocks(String... fundNames);

    boolean containAllFunds(String... fundNames);

    Portfolio getPortfolio();
}
