package com.example.autonova.repository;

import com.example.autonova.entity.Appointment;
import com.example.autonova.entity.Dealership;
import com.example.autonova.entity.User;
import com.example.autonova.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByCustomer(User customer);
    
    @org.springframework.data.jpa.repository.Query("SELECT a FROM Appointment a JOIN FETCH a.dealership JOIN FETCH a.car c JOIN FETCH c.brand LEFT JOIN FETCH a.cse WHERE a.customer = :customer")
    List<Appointment> findByCustomerWithDetails(@org.springframework.data.repository.query.Param("customer") User customer);

    List<Appointment> findByCse(User cse);
    
    @org.springframework.data.jpa.repository.Query("SELECT a FROM Appointment a JOIN FETCH a.customer JOIN FETCH a.dealership JOIN FETCH a.car c JOIN FETCH c.brand WHERE a.cse = :cse")
    List<Appointment> findByCseWithDetails(@org.springframework.data.repository.query.Param("cse") User cse);

    List<Appointment> findByDealership(Dealership dealership);
    
    @org.springframework.data.jpa.repository.Query("SELECT a FROM Appointment a JOIN FETCH a.customer JOIN FETCH a.car c JOIN FETCH c.brand LEFT JOIN FETCH a.cse WHERE a.dealership = :dealership")
    List<Appointment> findByDealershipWithDetails(@org.springframework.data.repository.query.Param("dealership") Dealership dealership);

    List<Appointment> findByStatus(AppointmentStatus status);
}
