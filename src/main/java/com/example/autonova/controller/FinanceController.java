package com.example.autonova.controller;

import com.example.autonova.entity.User;
import com.example.autonova.service.FinanceService;
import com.example.autonova.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/finance")
public class FinanceController {

    private final FinanceService financeService;
    private final UserRepository userRepository;

    public FinanceController(FinanceService financeService, UserRepository userRepository) {
        this.financeService = financeService;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        
        model.addAttribute("user", user);
        
        if (user.getBrand() != null) {
            model.addAttribute("type", "BRAND");
            model.addAttribute("brand", user.getBrand());
            model.addAttribute("stats", financeService.getBrandStats(user.getBrand()));
        } else if (user.getDealership() != null) {
            model.addAttribute("type", "DEALERSHIP");
            model.addAttribute("dealership", user.getDealership());
            model.addAttribute("stats", financeService.getDealershipStats(user.getDealership()));
        } else {
            return "redirect:/?error=noAssignment";
        }
        
        return "finance/dashboard";
    }
}
