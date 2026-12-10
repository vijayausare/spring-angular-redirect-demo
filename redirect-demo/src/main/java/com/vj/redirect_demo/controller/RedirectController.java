package com.vj.redirect_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class RedirectController {

    // Point this to your local Angular app (or https://angular.dev to test without Angular running)
    private static final String ANGULAR_BASE_URL = "http://localhost:4200";

    @GetMapping("/launch")
    public ResponseEntity<Void> launchAngular(
            @RequestParam(defaultValue = "reports") String module) {

        String targetUrl = switch (module) {
            case "reports" -> ANGULAR_BASE_URL + "/reports?source=html-portal";
            case "billing" -> ANGULAR_BASE_URL + "/billing?source=html-portal";
            default -> ANGULAR_BASE_URL + "/home";
        };

        return ResponseEntity.status(HttpStatus.FOUND) // HTTP 302
                .location(URI.create(targetUrl))
                .build();
    }
}