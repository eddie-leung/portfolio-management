package com.example.geektrust.model;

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
                    "overlappableStock is marked non-null but is null",
                    ex.getMessage()
            );
        }

        @Test
        @DisplayName("returns true when names match exactly")
        void givenSameName_thenReturnsTrue() {
            OverlappableStock stock1 = new Stock("Test Stock 1");
            OverlappableStock stock2 = new Stock("Test Stock 1");

            assertTrue(stock1.isOverlapping(stock2));
            assertTrue(stock2.isOverlapping(stock1));
        }

        @Test
        @DisplayName("returns false when names differ")
        void givenDifferentName_thenReturnsFalse() {
            Stock stock = new Stock("Test Stock 1");
            OverlappableStock other = new Stock("Test Stock 2");

            boolean actualResult = stock.isOverlapping(other);

            assertFalse(actualResult);
        }
    }

    @Nested
    @DisplayName("clone")
    class CloneTest {

        @Test
        @DisplayName("successfully clones stock")
        void shouldCloneStock() {
            Stock stock = new Stock("Test Stock");

            Stock clonedStock = stock.clone();

            assertNotNull(clonedStock);
        }

        @Test
        @DisplayName("cloned stock has same name as original")
        void clonedStockHasSameName() {
            Stock stock = new Stock("Test Stock");

            Stock clonedStock = stock.clone();

            assertEquals(stock.getName(), clonedStock.getName());
        }

        @Test
        @DisplayName("cloned stock is different instance")
        void clonedStockIsDifferentInstance() {
            Stock stock = new Stock("Test Stock");

            Stock clonedStock = stock.clone();

            assertNotSame(stock, clonedStock);
        }
    }
}