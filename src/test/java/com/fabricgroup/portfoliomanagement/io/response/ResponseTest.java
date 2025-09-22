package com.fabricgroup.portfoliomanagement.io.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResponseTest {

    @Test
    void getMessage() {
        String responseText = "This is the response text";
        Response response = new Response(responseText);
        
        assertEquals(responseText, response.message() );
    }
}