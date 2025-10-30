package com.example.arkapurchase.domain.ports.in;

import java.util.List;
import java.util.Optional;

import com.example.arkapurchase.domain.model.Purchase;

public interface PurchaseUseCase {

    Purchase createPurchase(Purchase purchase);
    Optional <Purchase> getPurchaseById(Long id);
    List<Purchase> getAllPurchases();
    Purchase updatePurchase(Long id, Purchase purchase);
    void deletePurchase(Long id);
    List<Purchase> getPurchasesByStatus(String status);
}
