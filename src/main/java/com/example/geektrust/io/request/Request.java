package com.example.geektrust.io.request;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.UserOutput;
import lombok.Getter;
import lombok.NonNull;
import lombok.Value;

import static java.util.Arrays.copyOfRange;

@Value
@Getter
public class Request {

    Operation operation;

    String[] parameters;

    private Request(@NonNull Operation operation, @NonNull String[] parameters) {
        this.operation = operation;
        this.parameters = parameters;
    }

    public static Request of(String... requestComponents) {
        if (requestComponents == null || requestComponents.length == 0) {
            throw new IllegalArgumentException(UserOutput.INVALID_REQUEST.getText());
        }

        Operation operation = Operation.getOperationByRequestText(requestComponents[0]);

        String[] params = copyOfRange(requestComponents, 1, requestComponents.length);

        if (operation.getMinimumNumberOfParameters() > params.length) {
            throw new IllegalArgumentException(UserOutput.INVALID_REQUEST.getText());
        }

        return new Request(operation, params);
    }
}
