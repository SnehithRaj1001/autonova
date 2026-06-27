package com.example.autonova.repository;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrand(Brand brand);

    @org.springframework.data.jpa.repository.Query("SELECT c FROM Car c WHERE LOWER(c.model) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(c.brand.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(c.variant) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Car> findBySearch(String query);

    @org.springframework.data.jpa.repository.Query("SELECT c FROM Car c LEFT JOIN FETCH c.mediaList ml LEFT JOIN FETCH ml.media WHERE c.id = :id")
    java.util.Optional<Car> findByIdWithMediaAndBrand(Long id);
}
