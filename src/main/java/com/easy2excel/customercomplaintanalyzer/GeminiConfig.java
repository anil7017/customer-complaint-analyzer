package com.easy2excel.customercomplaintanalyzer;

import com.google.genai.Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    @Value("${google.api.key}")
    private String apiKey;

    @Bean
    public Client googleGenAiClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

}
