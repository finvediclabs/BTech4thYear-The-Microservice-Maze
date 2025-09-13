package com.example.serviceb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ServiceBController {
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/call-a")
    public String callServiceA() {
        // Bug: Calls Service A, which calls Service B, causing a loop
        return restTemplate.getForObject("http://localhost:8081/call-b", String.class);
    }
}
