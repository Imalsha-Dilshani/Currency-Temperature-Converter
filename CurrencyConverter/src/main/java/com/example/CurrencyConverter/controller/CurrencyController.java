package com.example.CurrencyConverter.controller;

import java.util.List;

import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CurrencyConverter.model.ApiKey; 
import com.example.CurrencyConverter.model.CurrencyLog;
import com.example.CurrencyConverter.repository.ApiKeyRepository; 
import com.example.CurrencyConverter.service.CurrencyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/currency")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  
public class CurrencyController {

    private final CurrencyService currencyService;
    private final ApiKeyRepository apiKeyRepository; 

    @PostMapping("/convert")
    public ResponseEntity<?> convertCurrency(  
            @RequestParam double amount, 
            @RequestParam String type,
            @RequestHeader("x-api-key") String apiKey) {  
         
        ApiKey keyRecord = apiKeyRepository.findByApiKey(apiKey);

        if (keyRecord == null) {
            
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized: Invalid API Key for Currency Converter");
        }

        
        CurrencyLog savedLog = currencyService.convertAndSave(amount, type);
        return ResponseEntity.ok(savedLog);
    }

    @GetMapping("/history")  
    public ResponseEntity<List<CurrencyLog>> getHistory() {
        return ResponseEntity.ok(currencyService.getAllLogs());
    }
    @GetMapping("/")
public String home() {
    return "Currency Converter Backend Running on Docker 🚀";
}
}