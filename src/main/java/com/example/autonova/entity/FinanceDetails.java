package com.example.autonova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "finance_details")
@Getter
@Setter
public class FinanceDetails extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buy_request_id", unique = true)
    private BuyRequest buyRequest;

    @Column(name = "loan_amount", precision = 12, scale = 2)
    private BigDecimal loanAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal emi;

    private Integer tenure;

    private boolean approved = false;
}
