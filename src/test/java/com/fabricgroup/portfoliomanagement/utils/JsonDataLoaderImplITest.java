package com.fabricgroup.portfoliomanagement.utils;

import com.fabricgroup.portfoliomanagement.entity.FundsEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class JsonDataLoaderImplITest {

    private JsonDataLoaderImpl dataLoader;

    @Nested
    @DisplayName("loadData")
    class LoadDataTest {

        @BeforeEach
        void setUp() {
            dataLoader = new JsonDataLoaderImpl();
        }

        @Test
        void loadData_WhenFileExists_ShouldLoadFundsSuccessfully() {
            FundsEntity fundsEntity = dataLoader.loadData("data/data.json", FundsEntity.class);

            assertNotNull(fundsEntity);
            assertNotNull(fundsEntity.funds());
            assertEquals(10, fundsEntity.funds().length);
            assertEquals("ICICI_PRU_NIFTY_NEXT_50_INDEX", fundsEntity.funds()[0].name());
            assertEquals(51, fundsEntity.funds()[0].stocks().length);
        }

        @Test
        void loadData_WhenFileDoesNotExist_ShouldThrowException() {
            assertThrows(RuntimeException.class, () ->
                    dataLoader.loadData("non_existent_file.json", FundsEntity.class)
            );
        }
    }
}