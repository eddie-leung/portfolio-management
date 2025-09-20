package com.example.geektrust.io;

import com.example.geektrust.io.request.Request;

public interface UserIO {

    Request nextRequest();

    boolean hasMoreRequest();

    void displayMessage(String message);
}
