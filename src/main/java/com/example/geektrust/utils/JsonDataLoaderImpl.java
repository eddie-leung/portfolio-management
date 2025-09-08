package com.example.geektrust.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonDataLoaderImpl implements DataLoader {

    @Override
    public <T> T loadData(String filePath, Class<T> clazz) {
        try {
            return new ObjectMapper().readValue(new File(filePath), clazz);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load data from file: " + filePath, e);
        }
    }
}
