package com.example.autonova.repository;

import com.example.autonova.entity.FinanceDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinanceDetailsRepository extends JpaRepository<FinanceDetails, Long> {
}
