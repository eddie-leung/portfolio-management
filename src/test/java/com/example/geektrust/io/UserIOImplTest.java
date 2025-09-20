package com.example.geektrust.io;

import com.example.geektrust.io.request.Request;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserIOImplTest {

    private UserIOImpl userIO;

    @BeforeEach
    void setUp() {
        userIO = new UserIOImpl("sample_input/input1.txt");
    }

    @Test
    void nextRequest() {
        Request request1 = userIO.nextRequest();
        Request request2 = userIO.nextRequest();
        Request request3 = userIO.nextRequest();
        Request request4 = userIO.nextRequest();
        Request request5 = userIO.nextRequest();
        Request request6 = userIO.nextRequest();

        assertEquals(Operation.CURRENT_PORTFOLIO, request1.getSupportedFunction());
        assertArrayEquals(new String[]{"AXIS_BLUECHIP", "ICICI_PRU_BLUECHIP", "UTI_NIFTY_INDEX"}, request1.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request2.getSupportedFunction());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request2.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request3.getSupportedFunction());
        assertArrayEquals(new String[]{"MIRAE_ASSET_LARGE_CAP"}, request3.getParameters());

        assertEquals(Operation.ADD_STOCK, request4.getSupportedFunction());
        assertArrayEquals(new String[]{"AXIS_BLUECHIP", "TCS"}, request4.getParameters());

        assertEquals(Operation.CALCULATE_OVERLAP, request5.getSupportedFunction());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request5.getParameters());

        assertEquals(Operation.OVERLAP_PERCENTAGE, request6.getSupportedFunction());
        assertArrayEquals(new String[]{"MIRAE_ASSET_EMERGING_BLUECHIP"}, request6.getParameters());
    }

    @Test
    void hasMoreRequest() {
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
}