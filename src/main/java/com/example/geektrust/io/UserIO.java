package com.example.geektrust.io;

import com.example.geektrust.io.request.Request;

public interface UserIO {

    <T extends Request> T nextRequest();

    boolean hasMoreRequest();

    void displayMessage(String message);
}
