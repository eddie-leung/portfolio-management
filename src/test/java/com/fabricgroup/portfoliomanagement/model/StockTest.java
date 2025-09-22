package com.fabricgroup.portfoliomanagement.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Stock")
class StockTest {

    @Nested
    @DisplayName("isOverlapping")
    class IsOverlappingTest {

        @Test
        @DisplayName("throws IllegalArgumentException when other stock is null")
        void givenNull_thenThrowsIllegalArgumentException() {
            Stock stock = new Stock("Test Stock");

            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> stock.isOverlapping(null));

            assertEquals(
                    "overlappable is marked non-null but is null",
                    ex.getMessage()
            );
        }

        @Test
        @DisplayName("returns true when names match exactly")
        void givenSameName_thenReturnsTrue() {
            Overlappable stock1 = new Stock("Test Stock 1");
            Overlappable stock2 = new Stock("Test Stock 1");

            assertTrue(stock1.isOverlapping(stock2));
            assertTrue(stock2.isOverlapping(stock1));
        }

        @Test
        @DisplayName("returns false when names differ")
        void givenDifferentName_thenReturnsFalse() {
            Stock stock = new Stock("Test Stock 1");
            Overlappable other = new Stock("Test Stock 2");

            boolean actualResult = stock.isOverlapping(other);

            assertFalse(actualResult);
        }
    }
}