package com.example.Kiemtragiuaky_5353.controller;

import com.example.Kiemtragiuaky_5353.entity.Student;
import com.example.Kiemtragiuaky_5353.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student) {
        studentService.register(student);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // Trả về trang login.html
    }
    // Thêm vào trong AuthController.java
    @GetMapping("/403")
    public String accessDenied() {
        return "access-denied"; // Trả về file access-denied.html trong templates
    }
}