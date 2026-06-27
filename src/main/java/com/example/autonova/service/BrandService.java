package com.example.autonova.service;

import com.example.autonova.entity.Brand;
import com.example.autonova.entity.Car;
import com.example.autonova.entity.User;
import com.example.autonova.repository.CarRepository;
import com.example.autonova.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final MediaService mediaService;
    private final com.example.autonova.repository.CarMediaRepository carMediaRepository;

    public BrandService(CarRepository carRepository, UserRepository userRepository, MediaService mediaService, com.example.autonova.repository.CarMediaRepository carMediaRepository) {
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.mediaService = mediaService;
        this.carMediaRepository = carMediaRepository;
    }

    public Brand getCurrentUserBrand() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        return user.getBrand();
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<Car> getCarsByBrand(Brand brand) {
        List<Car> cars = carRepository.findByBrand(brand);
        cars.forEach(car -> {
            org.hibernate.Hibernate.initialize(car.getMediaList());
            car.getMediaList().forEach(cm -> org.hibernate.Hibernate.initialize(cm.getMedia()));
        });
        return cars;
    }

    public void saveCar(Car car) {
        carRepository.save(car);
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

    @org.springframework.transaction.annotation.Transactional
    public void saveCarWithImages(Car car, org.springframework.web.multipart.MultipartFile[] images) {
        Car savedCar = carRepository.save(car);
        if (images != null) {
            for (int i = 0; i < images.length; i++) {
                org.springframework.web.multipart.MultipartFile image = images[i];
                if (!image.isEmpty()) {
                    try {
                        com.example.autonova.entity.Media media = mediaService.uploadImage(image);
                        com.example.autonova.entity.CarMedia carMedia = new com.example.autonova.entity.CarMedia();
                        carMedia.setCar(savedCar);
                        carMedia.setMedia(media);
                        carMedia.setSortOrder(i);
                        carMediaRepository.save(carMedia);
                    } catch (java.io.IOException e) {
                        // Log error or throw
                    }
                }
            }
        }
    }
}
