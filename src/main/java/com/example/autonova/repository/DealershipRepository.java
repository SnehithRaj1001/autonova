package com.example.autonova.repository;

import com.example.autonova.entity.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealershipRepository extends JpaRepository<Dealership, Long> {
    List<Dealership> findByApproved(boolean approved);
}
