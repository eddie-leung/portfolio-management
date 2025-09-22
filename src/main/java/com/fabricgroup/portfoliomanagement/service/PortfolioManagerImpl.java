package com.fabricgroup.portfoliomanagement.service;

import com.fabricgroup.portfoliomanagement.calculator.FundOverlappingCalculator;
import com.fabricgroup.portfoliomanagement.model.CalculateOverlappingStockOutcome;
import com.fabricgroup.portfoliomanagement.model.Fund;
import com.fabricgroup.portfoliomanagement.model.Portfolio;
import com.fabricgroup.portfoliomanagement.model.Stock;
import com.fabricgroup.portfoliomanagement.repository.FundRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class PortfolioManagerImpl implements PortfolioManager {

    private final Portfolio portfolio = new Portfolio();

    private final FundRepository fundRepository;

    private final FundOverlappingCalculator fundOverlappingCalculator;

    @Override
    public void addStock(String fundName, String... stockNames) {
        fundRepository.addStocks(fundName, Stock.of(stockNames));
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
                                        portfolioFund.calculateOverlappingStock(inputFund, fundOverlappingCalculator)))
                ).toList();
    }

    @Override
    public boolean containAllFunds(String... fundNames) {
        return fundRepository.containAllFunds(fundNames);
    }

    @Override
    public Portfolio getPortfolio() {
        return portfolio;
    }
}
