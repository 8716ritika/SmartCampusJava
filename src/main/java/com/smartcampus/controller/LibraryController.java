package com.smartcampus.controller;

import com.smartcampus.model.Student;
import com.smartcampus.service.BookingService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LibraryController {

    private final BookingService bookingService =
            new BookingService();

    @GetMapping("/library")
    public String showLibrary(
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
                "bookings",
                bookingService.getAllBookings()
        );

        return "library";
    }

    @PostMapping("/book-seat")
    public String bookSeat(
            @RequestParam String libraryName,
            @RequestParam int seatNumber,
            @RequestParam String bookingDate,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Student student = (Student) session.getAttribute(
                "loggedInStudent"
        );

        if (student == null) {
            return "redirect:/login";
        }

        boolean booked = bookingService.bookSeat(
                student.getStudentId(),
                libraryName,
                seatNumber,
                bookingDate
        );

        if (booked) {
            redirectAttributes.addFlashAttribute(
                    "message",
                    "Seat booked successfully!"
            );
        } else {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "This seat is already booked for that date."
            );
        }

        return "redirect:/library";
    }
}