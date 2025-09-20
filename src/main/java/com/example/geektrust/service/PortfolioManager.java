package com.example.geektrust.service;

import com.example.geektrust.model.CalculateOverlappingStockOutcome;
import java.util.List;

public interface PortfolioManager {
    void addStock(String fundName, String... stockNames);

    void currentPortfolio(String... fundNames);

    List<CalculateOverlappingStockOutcome> calculateOverlappingStocks(String... fundNames);

    boolean containAllFunds(String... fundNames);
}
