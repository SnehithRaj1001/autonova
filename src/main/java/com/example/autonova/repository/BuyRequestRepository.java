package com.example.autonova.repository;

import com.example.autonova.entity.BuyRequest;
import com.example.autonova.entity.Dealership;
import com.example.autonova.enums.BuyRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BuyRequestRepository extends JpaRepository<BuyRequest, Long> {
    List<BuyRequest> findByStatus(BuyRequestStatus status);
    List<BuyRequest> findByDealership(Dealership dealership);
    List<BuyRequest> findByCustomer(com.example.autonova.entity.User customer);
}
