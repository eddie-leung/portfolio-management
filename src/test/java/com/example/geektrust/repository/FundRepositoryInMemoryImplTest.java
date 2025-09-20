package com.example.geektrust.repository;

import com.example.geektrust.calculator.FundOverlappingCalculator;
import com.example.geektrust.entity.FundEntity;
import com.example.geektrust.entity.FundsEntity;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import com.example.geektrust.utils.DataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FundRepositoryInMemoryImplTest {

    @Mock
    private DataLoader dataLoader;

    @Mock
    private FundOverlappingCalculator fundOverlappingCalculator;

    private FundRepositoryInMemoryImpl repository;

    @BeforeEach
    void setUp() {
        when(dataLoader.loadData(any(), eq(FundsEntity.class))).thenReturn(
                new FundsEntity(
                        new FundEntity("FUND1", "STOCK1", "STOCK2"),
                        new FundEntity("FUND2", "STOCK2", "STOCK3"),
                        new FundEntity("FUND3", "STOCK2", "STOCK4")
                ));

        repository = new FundRepositoryInMemoryImpl(dataLoader, fundOverlappingCalculator, "data/data.json");
    }

    @Nested
    class GetFundsByNamesTest {
        @Test
        void shouldReturnMultipleFunds_whenFundsExist() {
            Set<Fund> funds = repository.getFundsByNames("FUND1", "FUND3");
            assertEquals(2, funds.size());
            assertTrue(funds.stream().anyMatch(f -> f.getName().equals("FUND1")));
            assertTrue(funds.stream().anyMatch(f -> f.getName().equals("FUND3")));
        }

        @Test
        void shouldReturnEmptySet_whenFundDoesNotExist() {
            Set<Fund> funds = repository.getFundsByNames("INVALID_FUND");
            assertTrue(funds.isEmpty());
        }

        @Test
        void shouldReturnEmptySet_whenNoFundNames() {
            Set<Fund> funds = repository.getFundsByNames();
            assertTrue(funds.isEmpty());
        }
    }

    @Nested
    class AddStocksTest {
        @Test
        void shouldReturnTrue_whenAddingNewStocksToExistingFund() {

            String fundName = "FUND1";

            assertEquals(2, repository.getFundsByNames(fundName).getFirst().getStocks().size());

            boolean result = repository.addStocks(fundName, Stock.of("STOCK3"), Stock.of("STOCK4"));

            assertTrue(result);
            assertEquals(4, repository.getFundsByNames(fundName).getFirst().getStocks().size());
        }

        @Test
        void shouldReturnTrue_whenAddingNewAndExistingStocksToExistingFund() {
            assertEquals(2, repository.getFundsByNames("FUND1").getFirst().getStocks().size());

            boolean result = repository.addStocks("FUND1", Stock.of("STOCK1"), Stock.of("STOCK3"));

            assertTrue(result);
            assertEquals(3, repository.getFundsByNames("FUND1").getFirst().getStocks().size());
        }

        @Test
        void shouldThrowIllegalArgumentException_whenFundDoesNotExist() {
            assertThrows(IllegalArgumentException.class, () ->
                    repository.addStocks("INVALID_FUND", Stock.of("STOCK1")));
        }

        @Test
        void shouldThrowIllegalArgumentException_whenFundNameIsNull() {
            assertThrows(IllegalArgumentException.class, () ->
                    repository.addStocks(null, Stock.of("STOCK1")));
        }

        @Test
        void shouldThrowIllegalArgumentException_whenStocksArrayIsNull() {
            assertThrows(IllegalArgumentException.class, () ->
                    repository.addStocks("FUND1", (Stock[]) null));
        }
    }
}