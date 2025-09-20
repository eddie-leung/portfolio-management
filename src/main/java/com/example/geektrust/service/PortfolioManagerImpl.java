package com.example.geektrust.service;

import com.example.geektrust.model.CalculateOverlappingStockOutcome;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Portfolio;
import com.example.geektrust.model.Stock;
import com.example.geektrust.repository.FundRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class PortfolioManagerImpl implements PortfolioManager {

    private final Portfolio portfolio = new Portfolio();

    @Autowired
    private FundRepository fundRepository;

    @Override
    public void addStock(String fundName, String... stockNames) {
        fundRepository.getFundsByNames(fundName)
                .stream()
                .findFirst()
                .ifPresent(fund -> fund.addStocks(Stock.of(stockNames)));
    }

    @Override
    public void currentPortfolio(String... fundNames) {
        portfolio.setFunds(fundRepository.getFundsByNames(fundNames));
    }

    @Override
    public List<CalculateOverlappingStockOutcome> calculateOverlappingStocks(String... fundNames) {
        Stream<Fund> inputFundsStream = fundRepository.getFundsByNames(fundNames).stream();

        return inputFundsStream
                .flatMap(inputFund ->
                        portfolio.getFunds().stream().map(
                                portfolioFund -> new CalculateOverlappingStockOutcome(portfolioFund, inputFund,
                                        portfolioFund.calculateOverlappingStock(inputFund)))
                ).toList();
    }

    @Override
    public boolean containAllFunds(String... fundNames) {
        return fundRepository.containAllFunds(fundNames);
    }
}
