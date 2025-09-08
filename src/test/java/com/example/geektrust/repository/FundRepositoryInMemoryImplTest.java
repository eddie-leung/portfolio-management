package com.example.geektrust.repository;

import com.example.geektrust.entity.FundEntity;
import com.example.geektrust.entity.FundsEntity;
import com.example.geektrust.model.Fund;
import com.example.geektrust.model.Stock;
import com.example.geektrust.utils.DataLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.openMocks;

class FundRepositoryInMemoryImplTest {

    @Mock
    private DataLoader dataLoader;

    private FundRepositoryInMemoryImpl repository;

    @BeforeEach
    void setUp() {
        try (AutoCloseable mocks = openMocks(this)) {
            when(dataLoader.loadData(any(), eq(FundsEntity.class))).thenReturn(
                    new FundsEntity(
                            new FundEntity("FUND1", new String[]{"STOCK1", "STOCK2"}),
                            new FundEntity("FUND2", new String[]{"STOCK2", "STOCK3"}),
                            new FundEntity("FUND3", new String[]{"STOCK2", "STOCK4"})
                    )
            );
            repository = new FundRepositoryInMemoryImpl(dataLoader);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
            assertEquals(2, repository.getFundsByNames("FUND1").stream().findFirst().get().getStocks().size());

            boolean result = repository.addStocks("FUND1", new Stock("STOCK3"), new Stock("STOCK4"));

            assertTrue(result);
            assertEquals(4, repository.getFundsByNames("FUND1").stream().findFirst().get().getStocks().size());
        }

        @Test
        void shouldReturnTrue_whenAddingNewAndExistingStocksToExistingFund() {
            assertEquals(2, repository.getFundsByNames("FUND1").stream().findFirst().get().getStocks().size());

            boolean result = repository.addStocks("FUND1", new Stock("STOCK1"), new Stock("STOCK3"));

            assertTrue(result);
            assertEquals(3, repository.getFundsByNames("FUND1").stream().findFirst().get().getStocks().size());
        }

        @Test
        void shouldReturnFalse_whenFundDoesNotExist() {
            boolean result = repository.addStocks("INVALID_FUND", new Stock("STOCK1"));
            assertFalse(result);
        }

        @Test
        void shouldThrowNullPointerException_whenFundNameIsNull() {
            assertThrows(NullPointerException.class, () ->
                    repository.addStocks(null, new Stock("STOCK1")));
        }

        @Test
        void shouldThrowNullPointerException_whenStocksArrayIsNull() {
            assertThrows(NullPointerException.class, () ->
                    repository.addStocks("FUND1", (Stock[]) null));
        }

    }
}