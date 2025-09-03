package com.example.practice3.controller;

import com.example.practice3.model.Question;
import com.example.practice3.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<?> getQuestions(@RequestParam Long categoryId, @RequestParam String lang) {
        try {
            List<Question> questions = questionService.getQuestionsByCategory(categoryId);

            if (questions == null || questions.isEmpty()) {
                String notFoundMsg = switch (lang) {
                    case "kz" -> "⚠️ Сұрақтар табылмады.";
                    case "en" -> "⚠️ Questions not found.";
                    default -> "⚠️ Вопросы не найдены.";
                };
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(notFoundMsg);
            }

            return ResponseEntity.ok(questions);
        } catch (Exception e) {
            System.err.println("Ошибка при получении вопросов: " + e.getMessage());

            String errorMsg = switch (lang) {
                case "kz" -> "⚠️ Сұрақтарды жүктеу кезінде қате.";
                case "en" -> "⚠️ Error while loading questions.";
                default -> "⚠️ Ошибка при загрузке вопросов.";
            };

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMsg);
        }
    }
}
