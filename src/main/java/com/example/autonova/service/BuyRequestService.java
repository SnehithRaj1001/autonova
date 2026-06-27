package com.example.autonova.service;

import com.example.autonova.entity.BuyRequest;
import com.example.autonova.entity.Car;
import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.User;
import com.example.autonova.enums.BuyRequestStatus;
import com.example.autonova.repository.BuyRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BuyRequestService {

    private final BuyRequestRepository buyRequestRepository;

    public BuyRequestService(BuyRequestRepository buyRequestRepository) {
        this.buyRequestRepository = buyRequestRepository;
    }

    @Transactional
    public void createBuyRequest(User customer, Dealership dealership, Car car) {
        BuyRequest request = new BuyRequest();
        request.setCustomer(customer);
        request.setDealership(dealership);
        request.setCar(car);
        request.setStatus(BuyRequestStatus.PENDING);
        buyRequestRepository.save(request);
    }

    public void updateStatus(Long requestId, BuyRequestStatus status) {
        BuyRequest request = buyRequestRepository.findById(requestId).orElseThrow();
        request.setStatus(status);
        buyRequestRepository.save(request);
    }

    public List<BuyRequest> getRequestsByCustomer(User customer) {
        return buyRequestRepository.findByCustomer(customer);
    }
}
