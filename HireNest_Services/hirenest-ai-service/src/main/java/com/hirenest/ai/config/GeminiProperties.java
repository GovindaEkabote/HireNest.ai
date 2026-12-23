package com.hirenest.ai.config;


import lombok.Builder;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "spring.ai.google.genai")
public class GeminiProperties {

    private String apiKey;
    private String model;
    private int maxOutputTokens = 2048;
    private double temperature = 0.7;
}
