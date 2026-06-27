package com.example.autonova.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/manager")
public class ManagerController {

    public ManagerController() {
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Stats logic
        return "manager/dashboard";
    }
}
