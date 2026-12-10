package com.vj.redirect_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/main-app")
@CrossOrigin(origins = "http://localhost:4200") // Allows dashboard-app to call /verify-code in Step 3
public class MainAppController {

    private static final String DASHBOARD_APP_URL = "http://localhost:4200/dashboard";

    // In-memory store for single-use codes (use Redis with TTL in production)
    private final Map<String, LaunchTicket> launchCodes = new ConcurrentHashMap<>();

    private record LaunchTicket(String username, String role, Instant expiresAt) {}

    // 1. Called by main-app UI when the user clicks the button
    @PostMapping("/launch-dashboard")
    public ResponseEntity<Map<String, Object>> launchDashboard(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        String username = resolveAuthenticatedUser(authHeader);
        if (username == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "User is not authenticated"));
        }

        // Create a one-time code that expires in 60 seconds
        String code = UUID.randomUUID().toString();
        launchCodes.put(code, new LaunchTicket(
                username,
                "USER",
                Instant.now().plusSeconds(60)
        ));

        String redirectUrl = DASHBOARD_APP_URL + "?code=" + code;
        return ResponseEntity.ok(Map.of("redirectUrl", redirectUrl));
    }

    // 2. Will be called by dashboard-app's Angular Guard in Step 3
    @PostMapping("/verify-code")
    public ResponseEntity<Map<String, Object>> verifyCode(@RequestBody Map<String, String> body) {
        String code = body.get("code");

        // remove() ensures a code can only ever be redeemed once
        LaunchTicket ticket = (code != null) ? launchCodes.remove(code) : null;

        if (ticket == null || Instant.now().isAfter(ticket.expiresAt())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Launch code is invalid, expired, or already used"));
        }

        return ResponseEntity.ok(Map.of(
                "username", ticket.username(),
                "role", ticket.role()
        ));
    }

    // Simulates checking the user's existing main-app session/JWT
    private String resolveAuthenticatedUser(String authHeader) {
        if ("Bearer valid-main-app-token".equals(authHeader)) {
            return "vijay.ausare";
        }
        return null;
    }
}