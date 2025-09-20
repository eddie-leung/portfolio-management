package com.example.geektrust.io;

public enum UserOutput {
    INVALID_REQUEST,
    FUND_NOT_FOUND,
    STOCK_ADDED,
    CURRENT_PORTFOLIO,
    CALCULATED_OVERLAP,
    OVERLAP_PERCENTAGE;

    public String getText() {
        return this.name();
    }
}
