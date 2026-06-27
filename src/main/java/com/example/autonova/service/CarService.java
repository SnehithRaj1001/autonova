package com.example.autonova.service;

import com.example.autonova.entity.Car;
import com.example.autonova.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<Car> getAllCars() {
        List<Car> cars = carRepository.findAll();
        cars.forEach(car -> {
            org.hibernate.Hibernate.initialize(car.getMediaList());
            car.getMediaList().forEach(cm -> org.hibernate.Hibernate.initialize(cm.getMedia()));
        });
        return cars;
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public Car getCarById(Long id) {
        Car car = carRepository.findById(id).orElseThrow();
        org.hibernate.Hibernate.initialize(car.getMediaList());
        car.getMediaList().forEach(cm -> org.hibernate.Hibernate.initialize(cm.getMedia()));
        if (car.getBrand() != null) {
            org.hibernate.Hibernate.initialize(car.getBrand());
        }
        return car;
    }
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<Car> searchCars(String query) {
        List<Car> cars = carRepository.findBySearch(query);
        cars.forEach(car -> {
            org.hibernate.Hibernate.initialize(car.getMediaList());
            car.getMediaList().forEach(cm -> org.hibernate.Hibernate.initialize(cm.getMedia()));
        });
        return cars;
    }
}
