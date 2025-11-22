package org.example.apigateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class FallbackController {

    private static final Logger logger = LoggerFactory.getLogger(FallbackController.class);

    @GetMapping("/userServiceFallback")
    public ResponseEntity<Map<String, Object>> userServiceFallback() {
        logger.warn("Circuit Breaker Fallback activated for User Service");
        return createFallbackResponse("User Service is temporarily unavailable - Circuit Breaker activated");
    }

    @GetMapping("/notificationServiceFallback")
    public ResponseEntity<Map<String, Object>> notificationServiceFallback() {
        logger.warn("Circuit Breaker Fallback activated for Notification Service");
        return createFallbackResponse("Notification Service is temporarily unavailable - Circuit Breaker activated");
    }

    private ResponseEntity<Map<String, Object>> createFallbackResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", message);
        response.put("status", HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("success", false);
        response.put("circuitBreaker", true);

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}