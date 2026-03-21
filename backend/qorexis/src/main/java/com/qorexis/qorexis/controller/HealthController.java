package com.qorexis.qorexis.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, Object> healthCheck() {

        return Map.of(
                "service", "Qorexis Backend",
                "status", "UP",
                "timestamp", System.currentTimeMillis()
        );
    }
}