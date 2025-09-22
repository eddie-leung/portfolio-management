package com.fabricgroup.portfoliomanagement.io.request;

import com.fabricgroup.portfoliomanagement.io.Operation;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Request")
class RequestTest {

    @Nested
    @DisplayName("of")
    class OfTest {
        @Test
        @DisplayName("should return Request for ADD_STOCK operation with passed parameters")
        void shouldReturnRequestForAddStocksWithPassedParameters() {
            Request request = Request.of("ADD_STOCK", "Test Fund", "Test Stock");

            assertEquals(Operation.ADD_STOCK, request.getOperation());
            assertArrayEquals(new String[]{"Test Fund", "Test Stock"}, request.getParameters());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request for ADD_STOCK operation with less than minimum number " +
                "of arguments")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestForAddStocksWithLessThanMinimumNumberOfArguments() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("ADD_STOCK", "Test Fund"));
        }

        @Test
        @DisplayName("should return Request for CURRENT_PORTFOLIO operation with passed parameters")
        void shouldReturnRequestForCurrentPortfolioWithPassedParameters() {
            Request request = Request.of("CURRENT_PORTFOLIO", "Test Fund");

            assertEquals(Operation.CURRENT_PORTFOLIO, request.getOperation());
            assertArrayEquals(new String[]{"Test Fund"}, request.getParameters());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request for CURRENT_PORTFOLIO operation with less than minimum number " +
                "of arguments")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestForCurrentPortfolioWithLessThanMinimumNumberOfArguments() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("CURRENT_PORTFOLIO"));
        }

        @Test
        @DisplayName("should return Request for CALCULATE_OVERLAP operation with passed parameters")
        void shouldReturnRequestForCalculateOverlapWithPassedParameters() {
            Request request = Request.of("CALCULATE_OVERLAP", "Test Fund");

            assertEquals(Operation.CALCULATE_OVERLAP, request.getOperation());
            assertArrayEquals(new String[]{"Test Fund"}, request.getParameters());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request for CALCULATE_OVERLAP operation with less than minimum " +
                "number of arguments")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestForCalculateOverlapWithLessThanMinimumNumberOfArguments() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("CURRENT_PORTFOLIO"));
        }

        @Test
        @DisplayName("should return Request for OVERLAP_PERCENTAGE operation with passed parameters")
        void shouldReturnRequestForOverlapPercentageWithPassedParameters() {
            Request request = Request.of("OVERLAP_PERCENTAGE", "Test Fund");

            assertEquals(Operation.OVERLAP_PERCENTAGE, request.getOperation());
            assertArrayEquals(new String[]{"Test Fund"}, request.getParameters());
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request for OVERLAP_PERCENTAGE operation with less than minimum" +
                " number of arguments")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestForOverlapPercentageWithLessThanMinimumNumberOfArguments() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("OVERLAP_PERCENTAGE"));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request with null operation")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestWithNullOperation() {
            assertThrows(IllegalArgumentException.class, () -> Request.of(null, "Test Fund"));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request with unrecognised operation")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestWithUnrecognisedOperation() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("Invalid Operation", "Test Fund"));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request with null parameters")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestWithNullParameters() {
            assertThrows(IllegalArgumentException.class, () -> Request.of("ADD_STOCK", null));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request with null")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestWithNull() {
            assertThrows(IllegalArgumentException.class, () -> Request.of(null));
        }

        @Test
        @DisplayName("should throw IllegalArgumentException when creating Request with empty array")
        void shouldThrowIllegalArgumentExceptionWhenCreatingRequestWithEmptyArray() {
            assertThrows(IllegalArgumentException.class, () -> Request.of(new String[0]));
        }
    }
}