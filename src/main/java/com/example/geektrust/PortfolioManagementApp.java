package com.example.geektrust;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.UserIO;
import com.example.geektrust.io.request.Request;
import com.example.geektrust.io.request.RequestHandler;
import lombok.AllArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

import static java.lang.String.format;

@SpringBootApplication
@AllArgsConstructor
public class PortfolioManagementApp implements CommandLineRunner {

    private Map<Operation, RequestHandler> requestHandlers;

    private UserIO userIO;

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(PortfolioManagementApp.class);
        application.setBannerMode(Banner.Mode.OFF);
        application.setHeadless(true);
        application.setLogStartupInfo(false);
        application.run(args);
    }

    @Override
    public void run(String... args) {
        while (userIO.hasMoreRequest()) {
            Request request = userIO.nextRequest();
            try {
                RequestHandler requestHandler = requestHandlers.get(request.getSupportedFunction());

                if (requestHandler == null) {
                   throw new IllegalArgumentException(format("Invalid operation %s", request.getSupportedFunction()));
                }

                requestHandler.handle(request);

            } catch(IllegalArgumentException exception) {
                userIO.displayMessage(exception.getMessage());
            }
        }
    }
}