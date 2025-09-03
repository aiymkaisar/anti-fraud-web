package com.example.practice3.controller;

import com.example.practice3.model.FraudTest;
import com.example.practice3.model.User;
import com.example.practice3.model.UserTestResult;
import com.example.practice3.service.FraudTestService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/fraud-test")
public class FraudTestController {

    private final FraudTestService service;

    @Autowired
    public FraudTestController(FraudTestService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<FraudTest> getAllTests() {
        return service.getAllTests();
    }

    @PostMapping("/check")
    public ResponseEntity<Map<String, Object>> checkAnswer(
            @RequestParam Long id,
            @RequestParam boolean answer,
            @RequestParam String lang,
            HttpSession session) {

        boolean isCorrect = service.checkAnswer(id, answer);
        String explanation = service.getExplanation(id, lang);

        User currentUser = (User) session.getAttribute("user");

        Map<String, Object> response = new HashMap<>();
        response.put("correct", String.valueOf(isCorrect));
        response.put("explanation", explanation);

        // Если пользователь вошел в систему, сохраняем его результат
        if (currentUser != null) {
            UserTestResult testResult = service.saveUserTestResult(currentUser.getId(), id, answer);

            response.put("saved", true);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user-results")
    public ResponseEntity<?> getUserTestResults(HttpSession session) {
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null) {
            // Если пользователь не авторизован
            Map<String, String> error = new HashMap<>();
            error.put("error", "Пользователь не авторизован");
            return ResponseEntity.badRequest().body(error);
        }

        List<UserTestResult> results = service.getUserTestResults(currentUser.getId());

        List<Map<String, Object>> formattedResults = results.stream()
                .map(result -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("testId", result.getTest().getId());
                    map.put("imageUrl", result.getTest().getImageUrl());
                    map.put("userAnswer", result.isUserAnswer());
                    map.put("isCorrect", result.isCorrect());
                    map.put("attemptTime", result.getAttemptTime().toString());
                    return map;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(formattedResults);
    }
}