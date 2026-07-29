package com.example.CurrencyConverter.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.CurrencyConverter.model.CurrencyLog;

@Repository
public interface CurrencyRepository extends MongoRepository<CurrencyLog, String> {
    
}