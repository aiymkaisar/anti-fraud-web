package com.example.practice3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/fraud-test-page")
public class TestPageController {
    @GetMapping
    public String showTestPage() {
        return "fraud-test"; // Загружает fraud-test.html из /templates/
    }
}
