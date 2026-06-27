package com.example.autonova.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final com.example.autonova.repository.BrandRepository brandRepository;
    private final com.example.autonova.repository.DealershipRepository dealershipRepository;
    private final com.example.autonova.repository.CarRepository carRepository;

    public HomeController(com.example.autonova.repository.BrandRepository brandRepository, com.example.autonova.repository.DealershipRepository dealershipRepository, com.example.autonova.repository.CarRepository carRepository) {
        this.brandRepository = brandRepository;
        this.dealershipRepository = dealershipRepository;
        this.carRepository = carRepository;
    }

    @GetMapping("/")
    public String home(org.springframework.ui.Model model) {
        model.addAttribute("brandCount", brandRepository.count());
        model.addAttribute("dealershipCount", dealershipRepository.count());
        model.addAttribute("carCount", carRepository.count());
        return "index";
    }
}
