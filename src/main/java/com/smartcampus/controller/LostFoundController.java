package com.smartcampus.controller;

import com.smartcampus.model.Student;
import com.smartcampus.service.LostFoundService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LostFoundController {

    private final LostFoundService lostFoundService =
            new LostFoundService();

    @GetMapping("/lost-found")
    public String showLostFound(
            HttpSession session,
            Model model) {

        Student student = (Student) session.getAttribute(
                "loggedInStudent"
        );

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", student);
        model.addAttribute(
                "items",
                lostFoundService.getAllItems()
        );

        return "lost-found";
    }

    @PostMapping("/report-item")
    public String reportItem(
            @RequestParam String itemName,
            @RequestParam String description,
            @RequestParam String location,
            @RequestParam String type,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Student student = (Student) session.getAttribute(
                "loggedInStudent"
        );

        if (student == null) {
            return "redirect:/login";
        }

        lostFoundService.reportItem(
                student.getStudentId(),
                itemName,
                description,
                location,
                type
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "Your item has been reported!"
        );

        return "redirect:/lost-found";
    }
}