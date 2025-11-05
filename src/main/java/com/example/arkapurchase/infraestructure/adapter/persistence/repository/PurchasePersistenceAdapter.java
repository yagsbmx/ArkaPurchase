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
    var entity = purchaseMapper.toEntity(purchase);
    var saved = purchaseJpaRepository.save(entity);
    return purchaseMapper.toDomain(saved);
  }

  @Override
  public Optional<Purchase> findById(Long id) {
    return purchaseJpaRepository.findById(id).map(purchaseMapper::toDomain);
  }

  @Override
  public List<Purchase> findAll() {
    return purchaseJpaRepository.findAll().stream().map(purchaseMapper::toDomain).toList();
  }

  @Override
  public List<Purchase> findByStatus(String status) {
    return purchaseJpaRepository.findByStatus(status).stream().map(purchaseMapper::toDomain).toList();
  }

  @Override
  public boolean existsById(Long id) {
    return purchaseJpaRepository.existsById(id);
  }

  @Override
  public void deleteById(Long id) {
    purchaseJpaRepository.deleteById(id);
  }
}
