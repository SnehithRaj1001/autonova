package com.example.autonova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "cars")
@Getter
@Setter
public class Car extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String model;

    @Column(length = 150)
    private String variant;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @Column(columnDefinition = "TEXT")
    private String specs;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL)
    private List<CarMedia> mediaList = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL)
    private List<Inventory> inventoryList = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL)
    private List<BuyRequest> buyRequests = new java.util.ArrayList<>();
}
