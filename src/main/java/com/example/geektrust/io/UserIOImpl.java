package com.example.geektrust.io;

import com.example.geektrust.io.request.Request;
import lombok.SneakyThrows;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class UserIOImpl implements UserIO {

    private static final String REQUEST_DELIMITER = " ";

    private Scanner scanner;

    public UserIOImpl() {
        scanner = new Scanner(System.in);
    }

    @SneakyThrows
    public UserIOImpl(String pathString) {
        Path path = Paths.get(pathString);
        scanner = new Scanner(Files.newInputStream(path));
    }

    public Request nextRequest() {
        String requestString = scanner.nextLine();
        String[] requestComponents = requestString.split(REQUEST_DELIMITER);

        return Request.Builder.build(requestComponents);
    }

    public boolean hasMoreRequest() {
        return scanner.hasNextLine();
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
