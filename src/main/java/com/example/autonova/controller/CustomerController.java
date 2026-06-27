package com.example.autonova.controller;

import com.example.autonova.entity.Appointment;
import com.example.autonova.entity.Car;
import com.example.autonova.entity.User;
import com.example.autonova.repository.UserRepository;
import com.example.autonova.service.AppointmentService;
import com.example.autonova.service.BuyRequestService;
import com.example.autonova.service.CarService;
import com.example.autonova.service.DealershipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CarService carService;
    private final AppointmentService appointmentService;
    private final BuyRequestService buyRequestService;
    private final UserRepository userRepository;
    private final DealershipService dealershipService;
    private final com.example.autonova.repository.InventoryRepository inventoryRepository;

    public CustomerController(CarService carService, AppointmentService appointmentService, BuyRequestService buyRequestService, UserRepository userRepository, DealershipService dealershipService, com.example.autonova.repository.InventoryRepository inventoryRepository) {
        this.carService = carService;
        this.appointmentService = appointmentService;
        this.buyRequestService = buyRequestService;
        this.userRepository = userRepository;
        this.dealershipService = dealershipService;
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        
        model.addAttribute("appointments", appointmentService.getAppointmentsByCustomer(user));
        model.addAttribute("requests", buyRequestService.getRequestsByCustomer(user));
        return "customer/dashboard";
    }

    @GetMapping("/cars")
    public String browseCars(@org.springframework.web.bind.annotation.RequestParam(required = false) String search, Model model) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("cars", carService.searchCars(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("cars", carService.getAllCars());
        }
        return "customer/browse";
    }

    @GetMapping("/cars/{id}")
    public String viewCarDetails(@PathVariable Long id, Model model) {
        model.addAttribute("car", carService.getCarById(id));
        model.addAttribute("inventoryList", inventoryRepository.findByCarIdWithDealership(id));
        return "customer/car-details";
    }

    @GetMapping("/appointments/book")
    public String bookVisitForm(@org.springframework.web.bind.annotation.RequestParam Long carId, Model model) {
        model.addAttribute("car", carService.getCarById(carId));
        model.addAttribute("inventoryList", inventoryRepository.findByCarIdWithDealership(carId));
        return "customer/book-visit";
    }

    @org.springframework.web.bind.annotation.PostMapping("/appointments/book")
    public String bookAppointment(@org.springframework.web.bind.annotation.RequestParam Long carId, @org.springframework.web.bind.annotation.RequestParam Long dealershipId, @org.springframework.web.bind.annotation.RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE_TIME) java.time.LocalDateTime appointmentDate) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        Car car = carService.getCarById(carId);
        com.example.autonova.entity.Dealership dealership = dealershipService.getDealershipById(dealershipId);

        Appointment appointment = new Appointment();
        appointment.setCustomer(user);
        appointment.setCar(car);
        appointment.setDealership(dealership);
        appointment.setAppointmentDate(appointmentDate);
        appointmentService.bookAppointment(appointment);

        return "redirect:/customer/dashboard?success=appointmentBooked";
    }
    @GetMapping("/appointments")
    public String myAppointments(Model model) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        model.addAttribute("appointments", appointmentService.getAppointmentsByCustomer(user));
        return "customer/appointments";
    }

    @org.springframework.web.bind.annotation.PostMapping("/appointments/confirm")
    public String confirmPurchase(@org.springframework.web.bind.annotation.RequestParam Long appointmentId) {
        appointmentService.updateStatus(appointmentId, com.example.autonova.enums.AppointmentStatus.PURCHASE_CONFIRMED);
        return "redirect:/customer/appointments?success=purchaseConfirmed";
    }

}
