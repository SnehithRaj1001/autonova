package com.example.autonova.repository;

import com.example.autonova.entity.BrandCarOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandCarOfferRepository extends JpaRepository<BrandCarOffer, Long> {
}
