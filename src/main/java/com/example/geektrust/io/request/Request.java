package com.example.geektrust.io.request;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.UserOutput;

import java.util.Arrays;

public record Request(Operation supportedOperation, String[] parameters) {

    public Operation getSupportedFunction() {
        return supportedOperation;
    }

    public static class Builder {

        public static Request build(String[] requestComponents) {

            if (requestComponents == null || requestComponents.length == 0) {
                throw new IllegalArgumentException(UserOutput.INVALID_REQUEST.getText());
            }

            Operation supportedOperation = Operation.getOperationByRequestText(requestComponents[0]);
            String[] parameters = Arrays.copyOfRange(requestComponents, 1, requestComponents.length);

            return new Request(supportedOperation, parameters);
        }
    }
}
