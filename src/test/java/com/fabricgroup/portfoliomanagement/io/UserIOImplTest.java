package com.fabricgroup.portfoliomanagement.io;

import com.fabricgroup.portfoliomanagement.io.request.Request;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserIOImplTest {

    private UserIOImpl userIO;

    @BeforeEach
    void setUp() {
        userIO = new UserIOImpl("sample_input/input1.txt");
    }

    @Test
    @DisplayName("should construct requests from input file")
    void shouldConstructRequestsFromFile() {
        Request request1 = userIO.nextRequest();
        Request request2 = userIO.nextRequest();
        Request request3 = userIO.nextRequest();
        Request request4 = userIO.nextRequest();
        Request request5 = userIO.nextRequest();
        Request request6 = userIO.nextRequest();

        assertEquals(Operation.CURRENT_PORTFOLIO, request1.getOperation());
        assertArrayEquals(new String[]{"AXIS_BLUECHIP", "ICICI_PRU_BLUECHIP", "UTI_NIFTY_INDEX"}, request1.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request2.getOperation());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request2.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request3.getOperation());
        assertArrayEquals(new String[]{"MIRAE_ASSET_LARGE_CAP"}, request3.getParameters());

        assertEquals(Operation.ADD_STOCK, request4.getOperation());
        assertArrayEquals(new String[]{"AXIS_BLUECHIP", "TCS"}, request4.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request5.getOperation());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request5.getParameters());

        assertEquals(Operation.OVERLAP_PERCENTAGE, request6.getOperation());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request6.getParameters());
    }

    @Test
    @DisplayName("should return true when there are more requests to process")
    void shouldReturnTrueWhenThereAreMoreRequestsToProcess() {
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertTrue(userIO.hasMoreRequest());
        userIO.nextRequest();
        assertFalse(userIO.hasMoreRequest());
    }

    @Test
    @DisplayName("should throw FileNotFoundException when input file does not exist")
    void shouldThrowFileNotFoundExceptionWhenInputFileDoesNotExist() {
        String invalidInputFilePath = "sample_input/invalid_input.txt";
        FileNotFoundException actualResult = assertThrows(FileNotFoundException.class,
                () -> new UserIOImpl(invalidInputFilePath));

        assertEquals("Input file does not exist: " + invalidInputFilePath, actualResult.getMessage());
    }
}