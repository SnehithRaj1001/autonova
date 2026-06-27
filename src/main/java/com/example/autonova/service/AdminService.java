package com.example.autonova.service;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.User;
import com.example.autonova.repository.BrandRepository;
import com.example.autonova.repository.DealershipRepository;
import com.example.autonova.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminService {

    private final BrandRepository brandRepository;
    private final DealershipRepository dealershipRepository;
    private final UserRepository userRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    public AdminService(BrandRepository brandRepository, DealershipRepository dealershipRepository, UserRepository userRepository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.brandRepository = brandRepository;
        this.dealershipRepository = dealershipRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Brand Management
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    @Transactional
    public void registerBrandWithUser(Brand brand, String email, String password) {
        // 1. Save Brand
        Brand savedBrand = brandRepository.save(brand);

        // 2. Create and Save User
        User user = new User();
        user.setName(brand.getName() + " Official");
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(com.example.autonova.enums.Role.BRAND);
        user.setBrand(savedBrand);
        userRepository.save(user);
    }

    public void saveBrand(Brand brand) {
        brandRepository.save(brand);
    }

    // Dealership Management
    public List<Dealership> getAllDealerships() {
        return dealershipRepository.findAll();
    }

    @Transactional
    public void approveDealership(Long id) {
        Dealership dealership = dealershipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dealership not found"));
        dealership.setApproved(true);
        dealershipRepository.save(dealership);
    }

    public void saveDealership(Dealership dealership) {
        dealershipRepository.save(dealership);
    }

    @Transactional
    public void registerDealershipWithUser(Dealership dealership, String managerName, String email, String password) {
        // 1. Save Dealership (Auto-approve as it's created by Admin)
        dealership.setApproved(true);
        Dealership savedDealer = dealershipRepository.save(dealership);

        // 2. Create and Save Manager User
        User user = new User();
        user.setName(managerName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(com.example.autonova.enums.Role.MANAGER);
        user.setDealership(savedDealer);
        userRepository.save(user);
    }

    // User Management
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional
    public void saveUser(User user) {
        if (user.getId() == null) {
            user.setPassword(passwordEncoder.encode("password")); // Default password
            userRepository.save(user);
        } else {
            User existing = getUserById(user.getId());
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            existing.setRole(user.getRole());
            existing.setBrand(user.getBrand());
            existing.setDealership(user.getDealership());
            userRepository.save(existing);
        }
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        
        // If it's a BRAND user, delete the brand too (which cascades to cars, etc.)
        if (user.getRole() == com.example.autonova.enums.Role.BRAND && user.getBrand() != null) {
            brandRepository.delete(user.getBrand());
        }
        
        userRepository.deleteById(id);
    }

    @Transactional
    public void changeUserPassword(Long userId, String newPassword) {
        User user = getUserById(userId);
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Transactional
    public void changeUserPasswordWithVerification(Long targetUserId, String adminEmail, String adminPassword, String userCurrentPassword, String newPassword) {
        // 1. Verify Admin Password
        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        
        if (!passwordEncoder.matches(adminPassword, admin.getPassword())) {
            throw new RuntimeException("Admin password incorrect!");
        }

        // 2. Verify Target User Current Password
        User target = getUserById(targetUserId);
        if (!passwordEncoder.matches(userCurrentPassword, target.getPassword())) {
            throw new RuntimeException("Target user's current password incorrect!");
        }

        // 3. Update Target User Password
        target.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(target);
    }
}
