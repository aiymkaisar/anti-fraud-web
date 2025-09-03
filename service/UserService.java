package com.example.practice3.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.practice3.model.User;
import com.example.practice3.model.UserTestResult;
import com.example.practice3.repository.UserRepository;
import com.example.practice3.repository.UserTestResultRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserTestResultRepository testResultRepository;
    // используем BCryptPasswordEncoder
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository, UserTestResultRepository testResultRepository) {
        this.userRepository = userRepository;
        this.testResultRepository = testResultRepository;
    }

    public User registerUser(String login, String password, String email) {
        if (login == null
                || password == null
                || userRepository.existsByLogin(login)) {
            return null;
        }
        User u = new User();
        u.setLogin(login);
        // хэшируем пароль
        u.setPassword(passwordEncoder.encode(password));
        u.setEmail(email);
        u.setRole("USER");
        return userRepository.save(u);
    }

    public User authenticate(String login, String rawPassword) {
        Optional<User> opt = userRepository.findByLogin(login);
        if (opt.isEmpty()) {
            return null;
        }
        User u = opt.get();
        // сравниваем
        if (passwordEncoder.matches(rawPassword, u.getPassword())) {
            return u;
        }
        return null;
    }

    public List<UserTestResult> getUserTestResults(Long userId) {
        return testResultRepository.findByUserId(userId);
    }

    public Map<String, Object> getUserStatistics(Long userId) {
        Map<String, Object> statistics = new HashMap<>();

        //  статистику из базы данных
        Object[] stats = testResultRepository.getUserStatistics(userId);

        if (stats != null && stats.length >= 2) {
            int totalAttempts = ((Number) stats[0]).intValue();
            int correctAttempts = ((Number) stats[1]).intValue();
            double percentage = totalAttempts > 0 ? (correctAttempts * 100.0) / totalAttempts : 0;

            statistics.put("totalAttempts", totalAttempts);
            statistics.put("correctAttempts", correctAttempts);
            statistics.put("percentage", Math.round(percentage * 10.0) / 10.0); // Округляем до 1 знака
        } else {
            statistics.put("totalAttempts", 0);
            statistics.put("correctAttempts", 0);
            statistics.put("percentage", 0.0);
        }

        return statistics;
    }

    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }
}