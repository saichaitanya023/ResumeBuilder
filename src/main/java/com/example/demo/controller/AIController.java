package com.example.demo.controller;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AIService;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private AIService aiService;

    
    
    @CrossOrigin(origins = "*")
    @PostMapping("/generate")
    public Map<String, String> generateAI(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        String response = aiService.callMixtral(prompt);
        return Map.of("response", response);
    }
}

