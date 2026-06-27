package com.example.autonova.service;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.DistributionRequest;
import com.example.autonova.entity.Car;
import com.example.autonova.enums.DistributionRequestStatus;
import com.example.autonova.repository.DistributionRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DistributionService {

    private final DistributionRequestRepository repository;
    private final DealershipService dealershipService;

    public DistributionService(DistributionRequestRepository repository, DealershipService dealershipService) {
        this.repository = repository;
        this.dealershipService = dealershipService;
    }

    public List<DistributionRequest> getRequestsByBrand(Brand brand) {
        return repository.findByBrand(brand);
    }

    public List<DistributionRequest> getRequestsByDealership(Dealership dealership) {
        return repository.findByDealership(dealership);
    }

    @Transactional
    public void createRequest(Brand brand, Dealership dealership, Car car, int quantity, boolean byBrand) {
        DistributionRequest request = new DistributionRequest();
        request.setBrand(brand);
        request.setDealership(dealership);
        request.setCar(car);
        request.setQuantity(quantity);
        request.setRequestedByBrand(byBrand);
        request.setStatus(DistributionRequestStatus.PENDING);
        repository.save(request);
    }

    @Transactional
    public void updateStatus(Long requestId, DistributionRequestStatus status) {
        DistributionRequest request = repository.findById(requestId).orElseThrow();
        request.setStatus(status);
        
        if (status == DistributionRequestStatus.ACCEPTED) {
            // Add to dealership inventory
            dealershipService.addStock(request.getDealership().getId(), request.getCar().getId(), request.getQuantity());
        }
        
        repository.save(request);
    }
}
