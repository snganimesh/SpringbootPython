package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@RestController
@RequestMapping("/ai")
public class AIController {

    @PostMapping("/query")
    public String queryAI(@RequestBody String question) {
        RestTemplate restTemplate = new RestTemplate();
        String pythonServiceUrl = "http://localhost:8000/query";

        HttpEntity<String> request = new HttpEntity<>(question);
        ResponseEntity<String> response =
                restTemplate.postForEntity(pythonServiceUrl, request, String.class);

        return response.getBody();
    }
}
