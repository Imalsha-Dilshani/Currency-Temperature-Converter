package com.example.tempconverter.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.tempconverter.model.TemperatureLog;

@Repository
public interface TemperatureRepository extends MongoRepository<TemperatureLog, String> {

    // Exercise 2
    List<TemperatureLog> findByInputUnitIgnoreCase(String inputUnit);

    // Discussion Question
    List<TemperatureLog> findByInputTemperatureGreaterThan(double temperature);

}