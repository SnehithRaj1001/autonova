package com.example.autonova.repository;

import com.example.autonova.entity.DealershipCarRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealershipCarRequestRepository extends JpaRepository<DealershipCarRequest, Long> {
}
