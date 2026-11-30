package com.smartcampus.controller;

import com.smartcampus.model.Student;
import com.smartcampus.service.CampusIssueService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CampusIssueController {

    private final CampusIssueService issueService =
            new CampusIssueService();

    @GetMapping("/campus-issues")
    public String showIssues(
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
                "issues",
                issueService.getAllIssues()
        );

        return "campus-issues";
    }

    @PostMapping("/report-issue")
    public String reportIssue(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String location,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Student student = (Student) session.getAttribute(
                "loggedInStudent"
        );

        if (student == null) {
            return "redirect:/login";
        }

        issueService.reportIssue(
                student.getStudentId(),
                title,
                description,
                location
        );

        redirectAttributes.addFlashAttribute(
                "message",
                "Your campus issue has been reported!"
        );

        return "redirect:/campus-issues";
    }
}