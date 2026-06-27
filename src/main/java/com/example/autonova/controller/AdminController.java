package com.example.autonova.controller;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Dealership;
import com.example.autonova.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("brands", adminService.getAllBrands());
        model.addAttribute("dealerships", adminService.getAllDealerships());
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", adminService.getAllUsers());
        model.addAttribute("newUser", new com.example.autonova.entity.User());
        model.addAttribute("roles", com.example.autonova.enums.Role.values());
        model.addAttribute("dealerships", adminService.getAllDealerships());
        model.addAttribute("brands", adminService.getAllBrands());
        return "admin/users";
    }

    @PostMapping("/users")
    public String saveUser(@ModelAttribute com.example.autonova.entity.User user) {
        adminService.saveUser(user);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/password/{id}")
    public String changeUserPassword(@PathVariable Long id, 
                                     @RequestParam String adminPassword,
                                     @RequestParam String userCurrentPassword,
                                     @RequestParam String newPassword,
                                     @AuthenticationPrincipal UserDetails adminDetails,
                                     RedirectAttributes redirectAttributes) {
        try {
            adminService.changeUserPasswordWithVerification(id, adminDetails.getUsername(), adminPassword, userCurrentPassword, newPassword);
            redirectAttributes.addFlashAttribute("success", "Password updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Verification failed: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    // Brands
    @GetMapping("/brands")
    public String brands(Model model) {
        model.addAttribute("brands", adminService.getAllBrands());
        model.addAttribute("newBrand", new Brand());
        return "admin/brands";
    }

    @PostMapping("/brands")
    public String addBrand(@ModelAttribute Brand brand, 
                           @RequestParam String email, 
                           @RequestParam String password) {
        adminService.registerBrandWithUser(brand, email, password);
        return "redirect:/admin/brands";
    }

    // Dealerships
    @GetMapping("/dealerships")
    public String dealerships(Model model) {
        model.addAttribute("dealerships", adminService.getAllDealerships());
        model.addAttribute("newDealership", new Dealership());
        return "admin/dealerships";
    }

    @PostMapping("/dealerships")
    public String addDealership(@ModelAttribute Dealership dealership,
                                @RequestParam String managerName,
                                @RequestParam String email,
                                @RequestParam String password) {
        adminService.registerDealershipWithUser(dealership, managerName, email, password);
        return "redirect:/admin/dealerships";
    }

    @PostMapping("/dealerships/approve/{id}")
    public String approveDealership(@PathVariable Long id) {
        adminService.approveDealership(id);
        return "redirect:/admin/dealerships";
    }
}
