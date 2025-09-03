package com.example.practice3.controller;
import com.example.practice3.service.SafeBrowsingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SafeBrowsingController {

    private final SafeBrowsingService safeBrowsingService;

    public SafeBrowsingController(SafeBrowsingService safeBrowsingService) {
        this.safeBrowsingService = safeBrowsingService;
    }

    @PostMapping("/check-url")
    public ResponseEntity<String> checkUrl(@RequestBody Map<String, String> request) {
        String url = request.get("url");
        String lang = request.getOrDefault("lang", "ru");
        String result = safeBrowsingService.checkUrlSafety(url, lang);
        return ResponseEntity.ok(result);
    }
}