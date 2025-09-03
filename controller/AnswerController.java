package com.example.practice3.controller;

import com.example.practice3.service.AnswerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/answer")
public class AnswerController {
    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @GetMapping
    public ResponseEntity<Map<String, String>> getAnswer(@RequestParam("questionId") Long questionId,
                                                         @RequestParam("language") String language) {
        try {
            String answer = answerService.getAnswer(questionId, language);

            if (answer == null || answer.isEmpty()) {
                String notFoundMsg = switch (language) {
                    case "kz" -> "⚠️ Жауап табылмады.";
                    case "en" -> "⚠️ Answer not found.";
                    default -> "⚠️ Ответ не найден.";
                };
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", notFoundMsg));
            }

            return ResponseEntity.ok(Map.of("answer", answer));

        } catch (Exception e) {
            System.err.println("Ошибка при получении ответа: " + e.getMessage());

            String errorMsg = switch (language) {
                case "kz" -> "⚠️ Жауапты жүктеу кезінде қате.";
                case "en" -> "⚠️ Error while loading the answer.";
                default -> "⚠️ Ошибка при загрузке ответа.";
            };

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", errorMsg));
        }
    }
}
