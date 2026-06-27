package com.example.autonova.controller;

import com.example.autonova.entity.Dealership;
import com.example.autonova.service.DealershipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/dealership")
public class DealershipController {

    private final DealershipService dealershipService;
    private final com.example.autonova.service.DistributionService distributionService;
    private final com.example.autonova.service.CarService carService;
    private final com.example.autonova.service.AppointmentService appointmentService;

    public DealershipController(DealershipService dealershipService, com.example.autonova.service.DistributionService distributionService, com.example.autonova.service.CarService carService, com.example.autonova.service.AppointmentService appointmentService) {
        this.dealershipService = dealershipService;
        this.distributionService = distributionService;
        this.carService = carService;
        this.appointmentService = appointmentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Dealership dealership = dealershipService.getCurrentUserDealership();
        if (dealership == null) {
            return "redirect:/login?error=noDealershipAssigned";
        }
        model.addAttribute("dealership", dealership);
        model.addAttribute("inventory", dealershipService.getInventoryByDealership(dealership));
        return "dealership/dashboard";
    }

    @GetMapping("/distribution")
    public String viewDistribution(Model model) {
        Dealership dealership = dealershipService.getCurrentUserDealership();
        model.addAttribute("requests", distributionService.getRequestsByDealership(dealership));
        model.addAttribute("cars", carService.getAllCars());
        return "dealership/distribution";
    }

    @PostMapping("/distribution/order")
    public String placeOrder(@RequestParam Long carId, @RequestParam int quantity) {
        Dealership dealer = dealershipService.getCurrentUserDealership();
        com.example.autonova.entity.Car car = carService.getCarById(carId);
        distributionService.createRequest(car.getBrand(), dealer, car, quantity, false); // requestedByBrand = false
        return "redirect:/dealership/distribution?success=orderPlaced";
    }

    @PostMapping("/distribution/update")
    public String updateStatus(@RequestParam Long requestId, @RequestParam com.example.autonova.enums.DistributionRequestStatus status) {
        distributionService.updateStatus(requestId, status);
        return "redirect:/dealership/distribution?success=statusUpdated";
    }

    @GetMapping("/appointments")
    public String viewAppointments(Model model) {
        Dealership dealership = dealershipService.getCurrentUserDealership();
        if (dealership == null) {
            return "redirect:/login?error=noDealershipAssigned";
        }
        model.addAttribute("dealership", dealership);
        model.addAttribute("appointments", appointmentService.getAppointmentsByDealership(dealership));
        model.addAttribute("cses", dealershipService.getCSEsByDealership(dealership));
        return "dealership/appointments";
    }

    @PostMapping("/appointments/assign")
    public String assignCse(@RequestParam Long appointmentId, @RequestParam Long cseId) {
        appointmentService.assignCse(appointmentId, cseId);
        return "redirect:/dealership/appointments?success=assigned";
    }

    @PostMapping("/appointments/approve")
    public String approvePurchase(@RequestParam Long appointmentId) {
        appointmentService.updateStatus(appointmentId, com.example.autonova.enums.AppointmentStatus.CONVERTED);
        return "redirect:/dealership/appointments?success=purchaseApproved";
    }
}
