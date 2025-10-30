package com.example.arkapurchase.infraestructure.adapter.persistence.repository.purchasejpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.arkapurchase.infraestructure.adapter.persistence.entity.PurchaseEntity;

public interface PurchaseJpaRepository extends JpaRepository<PurchaseEntity, Long> {
    List<PurchaseEntity> findByStatus(String status);

}
