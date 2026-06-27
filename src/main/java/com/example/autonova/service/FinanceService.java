package com.example.autonova.service;

import com.example.autonova.entity.BuyRequest;
import com.example.autonova.entity.FinanceDetails;
import com.example.autonova.repository.BuyRequestRepository;
import com.example.autonova.repository.FinanceDetailsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class FinanceService {

    private final FinanceDetailsRepository financeDetailsRepository;
    private final BuyRequestRepository buyRequestRepository;
    private final com.example.autonova.repository.AppointmentRepository appointmentRepository;
    private final com.example.autonova.repository.InventoryRepository inventoryRepository;

    public FinanceService(FinanceDetailsRepository financeDetailsRepository, BuyRequestRepository buyRequestRepository, com.example.autonova.repository.AppointmentRepository appointmentRepository, com.example.autonova.repository.InventoryRepository inventoryRepository) {
        this.financeDetailsRepository = financeDetailsRepository;
        this.buyRequestRepository = buyRequestRepository;
        this.appointmentRepository = appointmentRepository;
        this.inventoryRepository = inventoryRepository;
    }

    public List<BuyRequest> getPendingFinanceRequests() {
        return buyRequestRepository.findAll().stream()
                .filter(r -> !r.isFinanceApproved())
                .toList();
    }

    @Transactional
    public void approveFinance(Long requestId, FinanceDetails details) {
        BuyRequest request = buyRequestRepository.findById(requestId).orElseThrow();
        details.setBuyRequest(request);
        details.setApproved(true);
        
        // Simple EMI calculation: (Loan / Tenure) * 1.1 (interest)
        BigDecimal totalWithInterest = details.getLoanAmount().multiply(new BigDecimal("1.1"));
        details.setEmi(totalWithInterest.divide(new BigDecimal(details.getTenure()), 2, RoundingMode.HALF_UP));
        
        financeDetailsRepository.save(details);
        request.setFinanceApproved(true);
        buyRequestRepository.save(request);
    }

    public java.util.Map<String, Object> getDealershipStats(com.example.autonova.entity.Dealership dealership) {
        List<com.example.autonova.entity.Appointment> converted = appointmentRepository.findByDealership(dealership).stream()
                .filter(a -> a.getStatus() == com.example.autonova.enums.AppointmentStatus.CONVERTED)
                .sorted((a, b) -> b.getUpdatedAt().compareTo(a.getUpdatedAt()))
                .toList();

        BigDecimal totalRevenue = converted.stream()
                .map(a -> a.getCar().getPrice())
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));

        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("revenue", totalRevenue);
        stats.put("salesCount", converted.size());
        stats.put("recentSales", converted.stream().limit(10).toList());
        stats.put("pendingFinance", buyRequestRepository.findByDealership(dealership).stream().filter(r -> !r.isFinanceApproved()).count());
        return stats;
    }

    public java.util.Map<String, Object> getBrandStats(com.example.autonova.entity.Brand brand) {
        List<com.example.autonova.entity.Appointment> brandSales = appointmentRepository.findAll().stream()
                .filter(a -> a.getCar().getBrand().getId().equals(brand.getId()) && a.getStatus() == com.example.autonova.enums.AppointmentStatus.CONVERTED)
                .toList();

        BigDecimal totalRevenue = brandSales.stream()
                .map(a -> a.getCar().getPrice())
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));

        int totalInventory = inventoryRepository.findAll().stream()
                .filter(i -> i.getCar().getBrand().getId().equals(brand.getId()))
                .mapToInt(i -> i.getQuantity())
                .sum();

        // Calculate performance by dealership
        java.util.Map<String, java.util.Map<String, Object>> performance = new java.util.HashMap<>();
        for (com.example.autonova.entity.Appointment sale : brandSales) {
            String dName = sale.getDealership().getName();
            performance.putIfAbsent(dName, new java.util.HashMap<>());
            java.util.Map<String, Object> dStat = performance.get(dName);
            dStat.put("name", dName);
            dStat.put("sales", (int) dStat.getOrDefault("sales", 0) + 1);
            dStat.put("revenue", ((BigDecimal) dStat.getOrDefault("revenue", BigDecimal.ZERO)).add(sale.getCar().getPrice()));
        }

        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("revenue", totalRevenue);
        stats.put("salesCount", brandSales.size());
        stats.put("totalInventory", totalInventory);
        stats.put("dealershipPerformance", performance.values().stream()
                .sorted((a, b) -> ((BigDecimal) b.get("revenue")).compareTo((BigDecimal) a.get("revenue")))
                .toList());
        return stats;
    }
}
