package com.fabricgroup.portfoliomanagement.io;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

@AllArgsConstructor
@Getter
public enum Operation {
    CURRENT_PORTFOLIO(1),
    CALCULATE_OVERLAP(1),
    OVERLAP_PERCENTAGE(1),
    ADD_STOCK(2);

    private final int minimumNumberOfParameters;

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
