package com.example.autonova.controller;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Car;
import com.example.autonova.entity.Dealership;
import com.example.autonova.service.BrandService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/brand")
public class BrandController {

    private final BrandService brandService;
    private final com.example.autonova.service.DistributionService distributionService;
    private final com.example.autonova.service.DealershipService dealershipService;
    private final com.example.autonova.service.CarService carService;
    private final com.example.autonova.repository.InventoryRepository inventoryRepository;

    public BrandController(BrandService brandService, com.example.autonova.service.DistributionService distributionService, com.example.autonova.service.DealershipService dealershipService, com.example.autonova.service.CarService carService, com.example.autonova.repository.InventoryRepository inventoryRepository) {
        this.brandService = brandService;
        this.distributionService = distributionService;
        this.dealershipService = dealershipService;
        this.carService = carService;
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Brand brand = brandService.getCurrentUserBrand();
        if (brand == null) {
            return "redirect:/login?error=noBrandAssigned";
        }
        model.addAttribute("brand", brand);
        model.addAttribute("cars", brandService.getCarsByBrand(brand));
        return "brand/dashboard";
    }

    @GetMapping("/cars/new")
    public String newCarForm(Model model) {
        model.addAttribute("car", new Car());
        return "brand/car-form";
    }

    @GetMapping("/cars/{id}")
    public String viewCarDetails(@PathVariable Long id, Model model) {
        Brand brand = brandService.getCurrentUserBrand();
        if (brand == null) {
            return "redirect:/brand/dashboard?error=noBrandAssigned";
        }
        com.example.autonova.entity.Car car = carService.getCarById(id);
        if (car.getBrand() == null || !car.getBrand().getId().equals(brand.getId())) {
            return "redirect:/brand/dashboard?error=unauthorized";
        }
        model.addAttribute("car", car);
        model.addAttribute("inventoryList", inventoryRepository.findByCarIdWithDealership(id));
        return "brand/car-details";
    }

    @PostMapping("/cars")
    public String saveCar(@ModelAttribute Car car, @RequestParam("images") org.springframework.web.multipart.MultipartFile[] images) {
        Brand brand = brandService.getCurrentUserBrand();
        car.setBrand(brand);
        brandService.saveCarWithImages(car, images);
        return "redirect:/brand/dashboard";
    }

    @GetMapping("/distribution")
    public String viewDistribution(Model model) {
        Brand brand = brandService.getCurrentUserBrand();
        model.addAttribute("requests", distributionService.getRequestsByBrand(brand));
        model.addAttribute("cars", brandService.getCarsByBrand(brand));
        model.addAttribute("dealerships", dealershipService.getAllApprovedDealerships());
        return "brand/distribution";
    }

    @PostMapping("/distribution/request")
    public String createRequest(@RequestParam Long carId, @RequestParam Long dealershipId, @RequestParam int quantity) {
        Brand brand = brandService.getCurrentUserBrand();
        Car car = brandService.getCarById(carId);
        Dealership dealer = dealershipService.getDealershipById(dealershipId);
        distributionService.createRequest(brand, dealer, car, quantity, true);
        return "redirect:/brand/distribution?success=requestSent";
    }

    @PostMapping("/distribution/update")
    public String updateStatus(@RequestParam Long requestId, @RequestParam com.example.autonova.enums.DistributionRequestStatus status) {
        distributionService.updateStatus(requestId, status);
        return "redirect:/brand/distribution?success=statusUpdated";
    }
}
