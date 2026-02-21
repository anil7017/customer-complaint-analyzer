package com.easy2excel.customercomplaintanalyzer;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/complaints")
public class AnalyzerController {
    private final GeminiService geminiService;
    private final ExcelService excelService;

    // Standard Spring Constructor Injection
    public AnalyzerController(GeminiService geminiService,ExcelService excelService) {
        this.geminiService = geminiService;
        this.excelService = excelService;
    }

    /**
     * Endpoint to analyze a customer complaint.
     * URL: POST http://localhost:8080/api/complaints/analyze
     * Body: "My product arrived broken and I want a refund!"
     */
    @PostMapping("/analyze")
    public String analyze(@RequestBody String complaintText) {
        return geminiService.analyzeComplaint(complaintText);
    }
    @PostMapping("/analyze-file")
    public String analyzeExcel(
            @RequestParam("file") MultipartFile file,
            @RequestParam("question") String question) throws IOException {

        // 1. Extract text from the uploaded Excel file
        String excelData = excelService.extractTextFromExcel(file.getInputStream());

        // 2. Send the data + question to Gemini
        return geminiService.analyzeComplaint(excelData, question);
    }
}
