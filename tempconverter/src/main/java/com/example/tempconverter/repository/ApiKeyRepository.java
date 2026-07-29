package com.example.tempconverter.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.tempconverter.model.ApiKey;

public interface ApiKeyRepository extends MongoRepository<ApiKey, String> {
    
    ApiKey findByApiKey(String apiKey);
}