package com.example.CurrencyConverter.service;  

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CurrencyConverter.model.CurrencyLog;
import com.example.CurrencyConverter.repository.CurrencyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final CurrencyRepository currencyRepository;

    public CurrencyLog convertAndSave(double amount, String type) {
        double result = 0;
        String inputUnit = "";
        String outputUnit = "";
        double exchangeRate = 300.0;  

        if ("USD_TO_LKR".equalsIgnoreCase(type)) {
            result = amount * exchangeRate;
            inputUnit = "USD";
            outputUnit = "LKR";
        } else if ("LKR_TO_USD".equalsIgnoreCase(type)) {
            result = amount / exchangeRate;
            inputUnit = "LKR";
            outputUnit = "USD";
        }

        CurrencyLog log = new CurrencyLog();
        log.setInputAmount(amount);
        log.setInputUnit(inputUnit);
        log.setOutputAmount(result);
        log.setOutputUnit(outputUnit);
        log.setTimestamp(LocalDateTime.now().toString());

        
        return currencyRepository.save(log);
    }

    public List<CurrencyLog> getAllLogs() {
        return currencyRepository.findAll();
    }
}