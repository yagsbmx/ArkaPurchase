package com.example.arkapurchase.infraestructure.adapter.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.domain.ports.out.PurchaseRepositoryPort;
import com.example.arkapurchase.infraestructure.adapter.persistence.repository.purchasejpa.PurchaseJpaRepository;
import com.example.arkapurchase.infraestructure.mapper.PurchaseMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PurchasePersistenceAdapter implements PurchaseRepositoryPort {

    private final PurchaseJpaRepository purchaseJpaRepository;
    private final PurchaseMapper purchaseMapper;

    @Override
    public Purchase save(Purchase purchase) {
        var purchaseEntity = purchaseMapper.toEntity(purchase);
        var savedPurchaseEntity = purchaseJpaRepository.save(purchaseEntity);
        return purchaseMapper.toDomain(savedPurchaseEntity);
    }

    @Override
    public Purchase update(Long id, Purchase purchase) {
        var existingPurchase = purchaseJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase not found with id: " + id));
        var purchaseEntity = purchaseMapper.toEntity(purchase);
        purchaseEntity.setId(existingPurchase.getId());
        var updatedPurchaseEntity = purchaseJpaRepository.save(purchaseEntity);
        return purchaseMapper.toDomain(updatedPurchaseEntity);
    }
    @Override
    public void delete(Long id) {
        if (!purchaseJpaRepository.existsById(id)) {
            throw new RuntimeException("Purchase not found with id: " + id);
        }
        purchaseJpaRepository.deleteById(id);
    }
    @Override
    public Iterable<Purchase> findByStatus(String status) {
        return purchaseJpaRepository.findByStatus(status)
                .stream()
                .map(purchaseMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Purchase> findById(Long id) {
        return purchaseJpaRepository.findById(id)
                .map(purchaseMapper::toDomain);
    }

    @Override
    public List<Purchase> findAll() {
        return purchaseJpaRepository.findAll()
                .stream()
                .map(purchaseMapper::toDomain)
                .toList();
    }
    
}
    