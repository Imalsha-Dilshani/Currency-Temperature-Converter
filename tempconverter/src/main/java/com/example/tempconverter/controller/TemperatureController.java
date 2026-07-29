package com.example.tempconverter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tempconverter.model.TemperatureLog;
import com.example.tempconverter.service.TemperatureService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/temperatures")
@RequiredArgsConstructor

public class TemperatureController {
    private final TemperatureService temperatureService;
    @PostMapping("/convert")
    public TemperatureLog convertTemperature(@RequestParam double value, @RequestParam String unit){
        return temperatureService.convertandsave (value, unit);
    }
    
    @GetMapping("/history")
    public java.util.List<TemperatureLog> getAllLogs(){
        return temperatureService.getAllLogs();
    }
    @GetMapping("/")
    public String home() {
    return "Temperature Converter Backend Running on Docker 🚀";
}
}