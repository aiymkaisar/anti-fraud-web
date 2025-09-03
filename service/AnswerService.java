package com.example.practice3.service;

import com.example.practice3.model.Answer;
import com.example.practice3.repository.AnswerRepository;
import org.springframework.stereotype.Service;

@Service
public class AnswerService {
    private final AnswerRepository answerRepository;

    public AnswerService(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    public String getAnswer(Long questionId, String language) {
        Answer answer = answerRepository.findByQuestionId(questionId);
        if (answer == null) return "Ответ не найден";

        return switch (language) {
            case "kz" -> answer.getAnswerKz();
            case "en" -> answer.getAnswerEn();
            default -> answer.getAnswerRu();
        };
    }
}
