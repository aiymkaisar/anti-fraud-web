package com.example.practice3.service;

import com.example.practice3.model.FraudTest;
import com.example.practice3.model.User;
import com.example.practice3.model.UserTestResult;
import com.example.practice3.repository.FraudTestRepository;
import com.example.practice3.repository.UserRepository;
import com.example.practice3.repository.UserTestResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FraudTestService {

    private final FraudTestRepository repository;
    private final UserRepository userRepository;
    private final UserTestResultRepository testResultRepository;

    @Autowired
    public FraudTestService(
            FraudTestRepository repository,
            UserRepository userRepository,
            UserTestResultRepository testResultRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.testResultRepository = testResultRepository;
    }

    public List<FraudTest> getAllTests() {
        return repository.findAllTestsOrdered();
    }

    public boolean checkAnswer(Long id, boolean userAnswer) {
        FraudTest test = repository.findById(id).orElse(null);
        return test != null && test.isFraud() == userAnswer;
    }

    public String getExplanation(Long id, String lang) {
        return repository.findById(id).map(test -> {
            return switch (lang.toLowerCase()) {
                case "kz" -> test.getExplanationKz();
                case "en" -> test.getExplanationEn();
                default -> test.getExplanationRu();
            };
        }).orElse("Түсініктеме табылмады");
    }
    public List<UserTestResult> getUserTestResults(Long userId) {
        return testResultRepository.findByUserId(userId);
    }


    @Transactional
    public UserTestResult saveUserTestResult(Long userId, Long testId, boolean userAnswer) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        FraudTest test = repository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Тест не найден"));

        boolean isCorrect = test.isFraud() == userAnswer;

        Optional<UserTestResult> existingResult = testResultRepository
                .findByUserIdAndTestId(userId, testId);

        UserTestResult result;

        if (existingResult.isPresent()) {
            result = existingResult.get();
            result.setUserAnswer(userAnswer);
            result.setCorrect(isCorrect);
        } else {
            result = new UserTestResult(user, test, userAnswer, isCorrect);
        }

        return testResultRepository.save(result);
    }
}