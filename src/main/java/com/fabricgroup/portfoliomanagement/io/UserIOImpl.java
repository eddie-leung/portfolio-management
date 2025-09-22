package com.fabricgroup.portfoliomanagement.io;

import com.fabricgroup.portfoliomanagement.io.request.Request;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

@Component
public class UserIOImpl implements UserIO {

    private static final String REQUEST_DELIMITER = " ";

    private final Scanner scanner;

    @SneakyThrows
    public UserIOImpl(@Value("${sample.input.file.path}") String pathString) {
        Path path = Paths.get(pathString);

        if (!Files.exists(path)) {
            throw new FileNotFoundException("Input file does not exist: " + pathString);
        }

        scanner = new Scanner(Files.newInputStream(path));
    }

    public Request nextRequest() {
        String requestString = scanner.nextLine();
        String[] requestComponents = requestString.split(REQUEST_DELIMITER);

        return Request.of(requestComponents);
    }

    public boolean hasMoreRequest() {
        return scanner.hasNextLine();
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
