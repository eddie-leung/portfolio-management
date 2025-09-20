package com.example.geektrust.io.request;

import com.example.geektrust.service.PortfolioManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OverlapPercentageRequestHandler implements RequestHandler {

    @Autowired
    private PortfolioManager portfolioManager;

    @Override
    public void handle(Request request) {
//        return new Response(UserOutput.OVERLAP_PERCENTAGE.getText());
    }
}
