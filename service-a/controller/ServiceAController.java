package com.example.servicea.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ServiceAController {
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/call-b")
    public String callServiceB() {
        // Bug: Calls Service B, which calls Service A, causing a loop
        return restTemplate.getForObject("http://localhost:8082/call-a", String.class);
    }
}
