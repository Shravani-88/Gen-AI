package org.com.example.service;

import org.springframework.stereotype.Service;

@Service
public class GenAIService {

    public String getFriendlyMessage(String error) {
        return "Error: " + error + "\nPlease correct your XML.";
    }
}
