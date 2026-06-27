package com.example.autonova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "dealerships")
@Getter
@Setter
public class Dealership extends BaseEntity {

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 255)
    private String location;

    @Column(nullable = false)
    private boolean approved = false;

    @OneToMany(mappedBy = "dealership")
    private List<User> employees;

    @OneToMany(mappedBy = "dealership", cascade = CascadeType.ALL)
    private List<Inventory> inventory;
}
