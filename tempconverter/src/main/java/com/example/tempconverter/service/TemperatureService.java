package com.example.tempconverter.service;

import org.springframework.stereotype.Service;

import com.example.tempconverter.model.TemperatureLog;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TemperatureService {
    private final com.example.tempconverter.repository.TemperatureRepository temperatureRepository;
    public TemperatureLog convertandsave(double value, String unit){
        double result;
        String outputUnit;
        if("CELSIUS".equalsIgnoreCase(unit)){
            result = (value * 9/5) + 32;
            outputUnit = "FAHRENHEIT";
        
        } else {
            result = (value - 32) * 5/9;
            outputUnit = "CELSIUS";
        }
        TemperatureLog log = new TemperatureLog();
        log.setInputTemperature(value);
        log.setInputUnit(unit);
        log.setOutputTemperature(result);
        log.setOutputUnit(outputUnit);
        log.setTimestamp(java.time.LocalDateTime.now().toString());
        return temperatureRepository.save(log);

    }
    public java.util.List<TemperatureLog> getAllLogs(){
        return temperatureRepository.findAll();
    }
}
