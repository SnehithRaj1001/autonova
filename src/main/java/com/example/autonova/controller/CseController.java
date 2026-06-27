package com.example.autonova.controller;

import com.example.autonova.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cse")
public class CseController {

    private final AppointmentService appointmentService;
    private final com.example.autonova.repository.UserRepository userRepository;

    public CseController(AppointmentService appointmentService, com.example.autonova.repository.UserRepository userRepository) {
        this.appointmentService = appointmentService;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        com.example.autonova.entity.User cse = userRepository.findByEmail(email).orElseThrow();
        model.addAttribute("cse", cse);
        model.addAttribute("appointments", appointmentService.getAppointmentsByCse(cse));
        return "cse/dashboard";
    }

    @org.springframework.web.bind.annotation.PostMapping("/appointments/update")
    public String updateStatus(@org.springframework.web.bind.annotation.RequestParam Long appointmentId, @org.springframework.web.bind.annotation.RequestParam com.example.autonova.enums.AppointmentStatus status) {
        appointmentService.updateStatus(appointmentId, status);
        return "redirect:/cse/dashboard?success=statusUpdated";
    }
}
