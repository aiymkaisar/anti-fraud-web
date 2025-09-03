package com.example.practice3.controller;

import com.example.practice3.service.AnswerService;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/bot")
public class BotController {
    private final AnswerService answerService;

    public BotController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @GetMapping("/answer")
    public String getAnswer(@RequestParam Long questionId, @RequestParam String language) {
        return answerService.getAnswer(questionId, language);
    }


}
