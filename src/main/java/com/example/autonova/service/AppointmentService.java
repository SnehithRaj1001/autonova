package com.example.autonova.service;

import com.example.autonova.entity.Appointment;
import com.example.autonova.entity.User;
import com.example.autonova.enums.AppointmentStatus;
import com.example.autonova.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final com.example.autonova.repository.UserRepository userRepository;
    private final com.example.autonova.repository.InventoryRepository inventoryRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, com.example.autonova.repository.UserRepository userRepository, com.example.autonova.repository.InventoryRepository inventoryRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.inventoryRepository = inventoryRepository;
    }

    public List<Appointment> getAppointmentsByCustomer(User customer) {
        return appointmentRepository.findByCustomerWithDetails(customer);
    }

    public List<com.example.autonova.entity.Appointment> getAppointmentsByDealership(com.example.autonova.entity.Dealership dealership) {
        return appointmentRepository.findByDealershipWithDetails(dealership);
    }

    public List<Appointment> getAppointmentsByCse(User cse) {
        return appointmentRepository.findByCseWithDetails(cse);
    }

    public void bookAppointment(Appointment appointment) {
        appointment.setStatus(AppointmentStatus.REQUESTED);
        appointmentRepository.save(appointment);
    }

    public void assignCse(Long appointmentId, Long cseId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        User cse = userRepository.findById(cseId).orElseThrow();
        appointment.setCse(cse);
        appointment.setStatus(AppointmentStatus.ASSIGNED);
        appointmentRepository.save(appointment);
    }

    @org.springframework.transaction.annotation.Transactional
    public void updateStatus(Long appointmentId, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        
        // Block any changes if the appointment is already CONVERTED
        if (appointment.getStatus() == AppointmentStatus.CONVERTED) {
            throw new RuntimeException("Cannot change status of a converted appointment");
        }
        
        // If status is being changed to CONVERTED, decrease inventory
        if (status == AppointmentStatus.CONVERTED && appointment.getStatus() != AppointmentStatus.CONVERTED) {
            com.example.autonova.entity.Inventory inventory = inventoryRepository.findByDealershipAndCar(appointment.getDealership(), appointment.getCar())
                    .orElseThrow(() -> new RuntimeException("No inventory found for this car at this dealership"));
            
            if (inventory.getQuantity() <= 0) {
                throw new RuntimeException("Vehicle is out of stock at this dealership");
            }
            
            inventory.setQuantity(inventory.getQuantity() - 1);
            inventoryRepository.save(inventory);
        }
        
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
    }
}
