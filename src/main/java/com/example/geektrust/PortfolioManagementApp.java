package com.example.geektrust;

import com.example.geektrust.io.Operation;
import com.example.geektrust.io.UserIO;
import com.example.geektrust.io.UserIOImpl;
import com.example.geektrust.io.request.Request;
import com.example.geektrust.io.request.RequestHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

import static java.lang.String.format;

@SpringBootApplication
public class PortfolioManagementApp implements CommandLineRunner {

    @Autowired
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
        if (args != null && args.length > 0) {
            userIO = new UserIOImpl(args[0]);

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
}