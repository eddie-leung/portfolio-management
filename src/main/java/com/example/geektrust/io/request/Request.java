package com.example.geektrust.io.request;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.UserOutput;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.Arrays;

@Getter
@EqualsAndHashCode
public class Request {

    private Operation supportedOperation;
    private String[] parameters;

    public Request(Operation supportedOperation, String[] parameters) {
        this.parameters = parameters;
        this.supportedOperation = supportedOperation;
    }

    public Operation getSupportedFunction() {
        return supportedOperation;
    }

//    public String[] getParameters() {
//        return parameters;
//    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Request)) return false;
//        Request request = (Request) o;
//        return supportedOperation == request.supportedOperation &&
//                Arrays.equals(parameters, request.parameters);
//    }
//
//    @Override
//    public int hashCode() {
//        int result = Objects.hash(supportedOperation);
//        result = 31 * result + Arrays.hashCode(parameters);
//        return result;
//    }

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
