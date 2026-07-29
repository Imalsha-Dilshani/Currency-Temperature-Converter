package com.example.CurrencyConverter.model; 

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "apiKey") 
public class ApiKey {

    @Id
    private String id;
    private String apiKey;
    private String owner;
    
    // Default Constructor
    public ApiKey() {}

    // Constructor with fields
    public ApiKey(String apiKey, String owner) {
        this.apiKey = apiKey;
        this.owner = owner;
    }

    // Getters and Setters
    public String getId() { 
        return id; 
    }
    
    public void setId(String id) { 
        this.id = id; 
    }

    public String getApiKey() { 
        return apiKey; 
    }
    
    public void setApiKey(String apiKey) { 
        this.apiKey = apiKey; 
    }

    public String getOwner() { 
        return owner; 
    }
    
    public void setOwner(String owner) { 
        this.owner = owner; 
    }
}