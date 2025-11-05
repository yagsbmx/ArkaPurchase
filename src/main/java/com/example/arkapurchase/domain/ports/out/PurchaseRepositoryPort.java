package com.example.arkapurchase.domain.ports.out;

import com.example.arkapurchase.domain.model.Purchase;
import java.util.List;
import java.util.Optional;

public interface PurchaseRepositoryPort {
  Purchase save(Purchase purchase);
  Optional<Purchase> findById(Long id);
  List<Purchase> findAll();
  List<Purchase> findByStatus(String status);
  boolean existsById(Long id);
  void deleteById(Long id);
}



