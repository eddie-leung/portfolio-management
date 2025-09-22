package com.fabricgroup.portfoliomanagement.io;

import com.fabricgroup.portfoliomanagement.io.request.Request;

public interface UserIO {

    Request nextRequest();

    boolean hasMoreRequest();

    void displayMessage(String message);
}
