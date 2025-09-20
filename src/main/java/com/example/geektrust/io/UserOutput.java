package com.example.geektrust.io;

public enum UserOutput {
    INVALID_REQUEST,
    FUND_NOT_FOUND;

    public String getText() {
        return this.name();
    }
}
