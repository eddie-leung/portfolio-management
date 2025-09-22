package com.fabricgroup.portfoliomanagement.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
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
