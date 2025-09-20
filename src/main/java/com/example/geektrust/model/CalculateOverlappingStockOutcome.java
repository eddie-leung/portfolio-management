package com.example.geektrust.model;

import java.math.BigDecimal;

public record CalculateOverlappingStockOutcome(
        Fund fundInPortfolio,
        Fund fundInput,
        BigDecimal overlappingStockValue) {}
