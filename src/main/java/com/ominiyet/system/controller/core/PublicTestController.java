package com.ominiyet.system.controller.core;

import com.ominiyet.system.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping({"/api/v1/public/test", "/api/public/test", "/test", "/api/test"})
public class PublicTestController {

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> checkApiHealth() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("status", "UP");
        data.put("service", "ominiyet-api");
        data.put("message", "Ominiyet API is running successfully");
        data.put("timestamp", LocalDateTime.now().toString());

        return ResponseEntity.ok(ApiResponse.ok("Test endpoint reachable and working.", data));
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("pong");
    }
}
