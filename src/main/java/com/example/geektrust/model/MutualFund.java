package com.example.geektrust.model;

import lombok.NonNull;
import java.math.BigDecimal;
import java.util.Set;

public interface MutualFund {

    boolean addStocks(@NonNull Stock... stocks);

    @NonNull Set<Stock> getStocks();

    @NonNull BigDecimal calculateOverlappingStock(MutualFund mutualFund);

    MutualFund clone();
}
