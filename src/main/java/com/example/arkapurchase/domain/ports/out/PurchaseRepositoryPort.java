package com.example.arkapurchase.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.example.arkapurchase.domain.model.Purchase;

public interface PurchaseRepositoryPort {

    Purchase save(Purchase purchase);
    Optional <Purchase> findById(Long id);
    List<Purchase> findAll();
    Purchase update(Long id, Purchase purchase);
    void delete(Long id);   
    Iterable<Purchase> findByStatus(String status);

}
