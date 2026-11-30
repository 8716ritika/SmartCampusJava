package com.smartcampus.controller;

import com.smartcampus.model.Student;
import com.smartcampus.service.StudentService;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final StudentService studentService = new StudentService();

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String studentId,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        Student student = new Student(
                studentId, name, email, password
        );

        boolean registered =
                studentService.registerStudent(student);

        if (!registered) {
            model.addAttribute(
                    "error",
                    "This email or student ID is already registered."
            );
            return "register";
        }

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginStudent(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Student student =
                studentService.login(email, password);

        if (student == null) {
            model.addAttribute(
                    "error",
                    "Invalid email or password."
            );
            return "login";
        }

        session.setAttribute("loggedInStudent", student);

        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logoutStudent(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}