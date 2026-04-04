package com.apigateway.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class FallbackController {
    @GetMapping("/fallbackRoute")
    public ResponseEntity<String> fallback() {
        return ResponseEntity.status(503).body("El servicio no está disponible en este momento. Inténtalo más tarde.");
    }
}