package com.example.autonova.entity;

import com.example.autonova.enums.DistributionRequestStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "distribution_requests")
@Getter
@Setter
public class DistributionRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dealership_id", nullable = false)
    private Dealership dealership;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Column(nullable = false)
    private int quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private DistributionRequestStatus status = DistributionRequestStatus.PENDING;

    @Column(name = "requested_by_brand")
    private boolean requestedByBrand = true; // true if Brand -> Dealer, false if Dealer -> Brand
}
