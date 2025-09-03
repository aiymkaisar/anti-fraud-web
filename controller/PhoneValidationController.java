package com.example.practice3.controller;
import com.example.practice3.service.PhoneValidationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PhoneValidationController {

    private final PhoneValidationService phoneValidationService;

    public PhoneValidationController(PhoneValidationService phoneValidationService) {
        this.phoneValidationService = phoneValidationService;
    }

    @GetMapping("/check-phone")
    public String checkPhone(@RequestParam String number, @RequestParam(defaultValue = "ru") String lang) {
        return phoneValidationService.validatePhoneNumber(number, lang);
    }
}