package com.example.autonova.service;

import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.Inventory;
import com.example.autonova.entity.User;
import com.example.autonova.repository.CarRepository;
import com.example.autonova.repository.DealershipRepository;
import com.example.autonova.repository.InventoryRepository;
import com.example.autonova.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DealershipService {

    private final InventoryRepository inventoryRepository;
    private final DealershipRepository dealershipRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    public DealershipService(InventoryRepository inventoryRepository, DealershipRepository dealershipRepository, UserRepository userRepository, CarRepository carRepository) {
        this.inventoryRepository = inventoryRepository;
        this.dealershipRepository = dealershipRepository;
        this.userRepository = userRepository;
        this.carRepository = carRepository;
    }

    @Transactional(readOnly = true)
    public Dealership getCurrentUserDealership() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        Dealership dealership = user.getDealership();
        if (dealership != null) {
            org.hibernate.Hibernate.initialize(dealership);
        }
        return dealership;
    }

    public List<Inventory> getInventoryByDealership(Dealership dealership) {
        return inventoryRepository.findByDealership(dealership);
    }

    @Transactional
    public void addStock(Long dealershipId, Long carId, int quantity) {
        Dealership dealership = dealershipRepository.findById(dealershipId).orElseThrow();
        // Check if item already exists in inventory
        Inventory inventory = inventoryRepository.findByDealership(dealership).stream()
                .filter(i -> i.getCar().getId().equals(carId))
                .findFirst()
                .orElse(null);

        if (inventory != null) {
            inventory.setQuantity(inventory.getQuantity() + quantity);
        } else {
            inventory = new Inventory();
            inventory.setDealership(dealership);
            inventory.setCar(carRepository.findById(carId).orElseThrow());
            inventory.setQuantity(quantity);
        }
        inventoryRepository.save(inventory);
    }

    public List<Dealership> getAllApprovedDealerships() {
        return dealershipRepository.findByApproved(true);
    }

    public Dealership getDealershipById(Long id) {
        return dealershipRepository.findById(id).orElseThrow();
    }

    public List<User> getCSEsByDealership(Dealership dealership) {
        return userRepository.findByRoleAndDealership(com.example.autonova.enums.Role.CUSTOMER_SERVICE_EXECUTIVE, dealership);
    }
}
