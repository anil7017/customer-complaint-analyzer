package com.easy2excel.customercomplaintanalyzer;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {
    private final Client client;

    public GeminiService(Client client) {
        this.client = client;
    }

    public String analyzeComplaint(String text) {
        var response = client.models.generateContent(
                "gemini-2.5-flash-lite",
                "Analyze this customer complaint and suggest a fix: " + text,
                null
        );
        return response.text();
    }

    public String analyzeComplaint(String excelData, String userQuestion) {
        String prompt = String.format(
                "Below is a list of customer complaints in TSV format:\n\n%s\n\n" +
                        "Question: %s\n\n" +
                        "Please provide a detailed analysis based only on the provided data.",
                excelData, userQuestion
        );

        GenerateContentResponse response = client.models.generateContent(
                "gemini-2.5-flash-lite",
                prompt,
                null
        );
        return response.text();
    }
}
