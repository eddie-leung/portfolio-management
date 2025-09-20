package com.example.geektrust.io.response;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResponseTest {

    private Response response;
    private String responseText = "This is the response text";

    @BeforeEach
    void setUp() {
        response = new Response(responseText);
    }

    @Test
    void getMessage() {
        assertEquals(responseText, response.message() );
    }
}