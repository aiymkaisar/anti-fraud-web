package com.example.practice3.controller;

import com.example.practice3.model.CheckRecord;
import com.example.practice3.model.User;
import com.example.practice3.model.UserTestResult;
import com.example.practice3.repository.CheckRecordRepository;
import com.example.practice3.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class UserController {

    private final UserService usersService;
    private final CheckRecordRepository checkRecordRepository;

    public UserController(UserService usersService, CheckRecordRepository checkRecordRepository) {
        this.usersService = usersService;
        this.checkRecordRepository = checkRecordRepository;
    }

    @GetMapping("/welcome")
    public String welcomePage() {
        return "welcome";
    }

    @GetMapping({"/login", "/register"})
    public String authPage(Model model) {
        model.addAttribute("form", new User());
        return "auth";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("form") User form,
                        Model model,
                        HttpSession session) {
        User auth = usersService.authenticate(form.getLogin(), form.getPassword());
        if (auth != null) {
            session.setAttribute("user", auth);
            if ("ADMIN".equals(auth.getRole())) {
                return "redirect:/admin";
            }
            return "redirect:/profile";
        }
        model.addAttribute("error", "Неверный логин или пароль");
        return "auth";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("form") User form,
                           Model model) {
        User u = usersService.registerUser(
                form.getLogin(),
                form.getPassword(),
                form.getEmail());
        if (u == null) {
            model.addAttribute("error", "Логин занят или некорректные данные");
            return "auth";
        }
        return "redirect:/login?registered";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/profile")
    public String profilePage(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", currentUser);

        Map<String, Object> statistics = usersService.getUserStatistics(currentUser.getId());
        model.addAttribute("stats", statistics);

        // Результаты тестов
        List<UserTestResult> testResults = usersService.getUserTestResults(currentUser.getId());
        model.addAttribute("testResults", testResults);

        List<CheckRecord> history = checkRecordRepository
                .findByUserIdOrderByCheckedAtDesc(currentUser.getId());
        model.addAttribute("history", history);

        return "profile";
    }

    @GetMapping("/api/user/statistics")
    @ResponseBody
    public Map<String, Object> getUserStatistics(HttpSession session) {
        User currentUser = (User) session.getAttribute("user");

        if (currentUser != null) {
            return usersService.getUserStatistics(currentUser.getId());
        }

        return Map.of(
                "totalAttempts", 0,
                "correctAttempts", 0,
                "percentage", 0.0
        );
    }
}
