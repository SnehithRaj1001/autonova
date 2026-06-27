package com.example.autonova.repository;

import com.example.autonova.entity.Car;
import com.example.autonova.entity.CarMedia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarMediaRepository extends JpaRepository<CarMedia, Long> {
    List<CarMedia> findByCar(Car car);
}
