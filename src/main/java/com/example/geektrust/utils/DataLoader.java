package com.example.geektrust.utils;

public interface DataLoader {

    <T> T loadData(String filePath, Class<T> clazz);
}
