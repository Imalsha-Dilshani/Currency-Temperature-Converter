package com.example.CurrencyConverter.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.CurrencyConverter.model.ApiKey;

public interface ApiKeyRepository extends MongoRepository<ApiKey, String> {
    
   
    ApiKey findByApiKey(String apiKey);
}