package com.smartcampus.controller;

import com.smartcampus.model.Student;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String showDashboard(
            HttpSession session,
            Model model) {

        Student student = (Student) session.getAttribute(
                "loggedInStudent"
        );

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", student);

        return "dashboard";
    }
}