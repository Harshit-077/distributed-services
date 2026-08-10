package com.example.backendtest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class HelloController {

    private final RestClient restClient;

    public HelloController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/")
    public String hello() {
        return restClient
                .get()
                .uri("/")
                .retrieve()
                .body(String.class);
    }
}