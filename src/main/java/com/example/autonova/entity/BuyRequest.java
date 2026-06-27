package com.example.autonova.entity;

import com.example.autonova.enums.BuyRequestStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "buy_requests")
@Getter
@Setter
public class BuyRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dealership_id", nullable = false)
    private Dealership dealership;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private BuyRequestStatus status = BuyRequestStatus.PENDING;

    @Column(name = "finance_approved")
    private boolean financeApproved = false;

    @OneToOne(mappedBy = "buyRequest", cascade = CascadeType.ALL)
    private FinanceDetails financeDetails;
}
