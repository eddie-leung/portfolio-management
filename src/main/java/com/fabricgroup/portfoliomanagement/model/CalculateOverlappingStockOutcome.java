package com.fabricgroup.portfoliomanagement.model;

import java.math.BigDecimal;

public record CalculateOverlappingStockOutcome(
        Fund fundInPortfolio,
        Fund fundInput,
        BigDecimal overlappingStockValue) {}
