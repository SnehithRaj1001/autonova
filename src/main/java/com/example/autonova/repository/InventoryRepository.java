package com.example.autonova.repository;

import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.Inventory;
import com.example.autonova.enums.InventoryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByDealership(Dealership dealership);
    java.util.Optional<Inventory> findByDealershipAndCar(Dealership dealership, com.example.autonova.entity.Car car);
    List<Inventory> findByStatus(InventoryStatus status);

    @org.springframework.data.jpa.repository.Query("SELECT i FROM Inventory i JOIN FETCH i.dealership WHERE i.car.id = :carId AND i.quantity > 0")
    List<Inventory> findByCarIdWithDealership(Long carId);
}
