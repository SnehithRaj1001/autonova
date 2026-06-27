package com.example.autonova.repository;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.DistributionRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DistributionRequestRepository extends JpaRepository<DistributionRequest, Long> {
    List<DistributionRequest> findByBrand(Brand brand);
    List<DistributionRequest> findByDealership(Dealership dealership);
}
