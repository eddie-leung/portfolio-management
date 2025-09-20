package com.example.geektrust.io;

import java.util.stream.Stream;

public enum Operation {
    CURRENT_PORTFOLIO, CALCULATE_OVERLAP, OVERLAP_PERCENTAGE, ADD_STOCK;

    public String getInputRequest() {
        return this.name();
    }

    public static Operation getOperationByRequestText(String requestText) {
        return Stream.of(Operation.values())
                .filter(supportedFunction -> supportedFunction.getInputRequest().equals(requestText))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(UserOutput.INVALID_REQUEST.getText()));
    }
}
