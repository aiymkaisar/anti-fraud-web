package com.example.practice3.controller;

import com.example.practice3.model.*;
import com.example.practice3.service.*;
import com.example.practice3.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryService categoryService, CategoryRepository categoryRepository) {
        this.categoryService = categoryService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<Category> getCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/localized")
    public ResponseEntity<?> getCategories(@RequestParam String lang) {
        try {
            List<Category> categories = categoryRepository.findAll();
            return ResponseEntity.ok(categories);
        } catch (Exception e) {
            System.err.println("Ошибка при получении категорий: " + e.getMessage());
            String errorMsg = switch (lang) {
                case "kz" -> "⚠️ Санатты жүктеу кезінде қате.";
                case "en" -> "⚠️ Error while loading categories.";
                default -> "⚠️ Ошибка при загрузке категорий.";
            };
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMsg);
        }
    }
}
