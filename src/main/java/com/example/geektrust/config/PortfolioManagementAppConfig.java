package com.example.geektrust.config;

import com.example.geektrust.calculator.FundOverlappingCalculator;
import com.example.geektrust.io.UserIO;
import com.example.geektrust.io.UserIOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PortfolioManagementAppConfig {

    @Autowired
    private FundOverlappingCalculator fundOverlappingCalculator;

    @Bean
    public UserIO userIO(@Value("${sample.input.file.path}") String sampleInputFilePath) {
        return sampleInputFilePath != null ? new UserIOImpl(sampleInputFilePath) : new UserIOImpl();
    }
}
