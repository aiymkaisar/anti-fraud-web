package com.example.practice3.controller;

import com.example.practice3.model.FraudTest;
import com.example.practice3.model.ContactMessage;
import com.example.practice3.repository.FraudTestRepository;
import com.example.practice3.repository.ContactMessageRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private FraudTestRepository fraudTestRepository;

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    private static final String UPLOAD_DIR = "C:/diploma1/diploma1/uploads/";



    @GetMapping
    public String adminPage(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        List<FraudTest> tests = fraudTestRepository.findAll();
        List<ContactMessage> messages = contactMessageRepository.findAll();

        model.addAttribute("tests", tests);
        model.addAttribute("messages", messages);
        return "admin";
    }

    @PostMapping("/add")
    public String addTest(@RequestParam("file") MultipartFile file,
                          @RequestParam("isFraud") boolean isFraud,
                          @RequestParam("explanationRu") String explanationRu,
                          @RequestParam("explanationKz") String explanationKz,
                          @RequestParam("explanationEn") String explanationEn) {
        try {
            String fileName = UUID.randomUUID().toString() + "-" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, file.getBytes());

            FraudTest test = new FraudTest();
            test.setImageUrl("/uploads/" + fileName);
            test.setFraud(isFraud);
            test.setExplanationRu(explanationRu);
            test.setExplanationKz(explanationKz);
            test.setExplanationEn(explanationEn);

            fraudTestRepository.save(test);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "redirect:/admin";
    }


    @PostMapping("/delete/{id}")
    public String deleteTest(@PathVariable Long id) {
        fraudTestRepository.deleteById(id);
        return "redirect:/admin";
    }

    @PostMapping("/submitMessage")
    public String submitMessage(@RequestParam String text,
                                @RequestParam String date,
                                @RequestParam String message) {
        ContactMessage contact = new ContactMessage();
        contact.setText(text);
        contact.setDate(date);
        contact.setMessage(message);
        contactMessageRepository.save(contact);
        return "redirect:/welcome#contact";
    }

    @PostMapping("/deleteMessage/{id}")
    public String deleteMessage(@PathVariable Long id) {
        contactMessageRepository.deleteById(id);
        return "redirect:/admin";
    }

    @GetMapping("/success")
    public String showSuccessPage() {
        return "success";
    }
}