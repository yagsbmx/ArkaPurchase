package com.example.arkapurchase.domain.ports.in;

import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

import java.util.List;
import java.util.Optional;

public interface PurchaseUseCase {

  Purchase createPurchase(Purchase purchase);
  Purchase checkoutFromCart(Long userId);

  List<Purchase> getAllPurchases();
  Optional<Purchase> getPurchaseById(Long id);
  List<Purchase> getPurchasesByStatus(String status);
  Purchase updatePurchase(Long id, Purchase updated);
  void deletePurchase(Long id);

  List<OrderResponseDto> validateAllOrders();
  List<OrderResponseDto> validateOrdersByStatus(String status);
}
