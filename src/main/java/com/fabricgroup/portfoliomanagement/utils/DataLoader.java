package com.fabricgroup.portfoliomanagement.utils;

public interface DataLoader {

    <T> T loadData(String filePath, Class<T> clazz);
}
