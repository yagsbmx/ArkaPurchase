package com.example.arkapurchase.application.service;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.domain.ports.in.PurchaseUseCase;
import com.example.arkapurchase.domain.ports.out.OrderPort;
import com.example.arkapurchase.domain.ports.out.PurchaseRepositoryPort;
import com.example.arkapurchase.domain.ports.out.ShoppingCartPort;
import com.example.arkapurchase.domain.ports.out.UserPort;
import com.example.arkapurchase.infraestructure.dto.cart.CartResponseDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PurchaseService implements PurchaseUseCase {

  private final PurchaseRepositoryPort purchaseRepository;
  private final ShoppingCartPort shoppingCartPort;
  private final OrderPort orderPort;
  private final UserPort userPort;

  @Override
  @Transactional
  public Purchase createPurchase(Purchase purchase) {
    if (purchase == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "purchase nulo");
    return purchaseRepository.save(purchase);
  }

  @Override
  @Transactional
  public Purchase checkoutFromCart(Long userId) {
    if (userId == null || userId <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId inválido");
    userPort.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    CartResponseDto cart = shoppingCartPort.getCartByUserId(userId);
    if (cart == null || cart.getItems() == null || cart.getItems().isEmpty())
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El carrito está vacío");

    OrderResponseDto order = orderPort.createFromCart(userId);
    if (order == null || order.getId() == null)
      throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "No se pudo crear la orden en order-service");

    shoppingCartPort.clearCart(userId);

    Purchase p = Purchase.builder()
        .clientId(userId)
        .orderId(order.getId())
        .status(order.getStatus())
        .totalAmount(order.getTotalAmount())
        .build();

    return purchaseRepository.save(p);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Purchase> getAllPurchases() {
    return purchaseRepository.findAll();
  }

  @Override
  @Transactional(readOnly = true)
  public Optional<Purchase> getPurchaseById(Long id) {
    if (id == null || id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id inválido");
    return purchaseRepository.findById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Purchase> getPurchasesByStatus(String status) {
    if (status == null || status.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status vacío");
    return purchaseRepository.findByStatus(status.trim().toUpperCase());
  }

  @Override
  @Transactional
  public Purchase updatePurchase(Long id, Purchase updated) {
    if (id == null || id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id inválido");
    if (updated == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "purchase nulo");

    return purchaseRepository.findById(id)
        .map(existing -> {
          if (updated.getStatus() != null) existing.setStatus(updated.getStatus().trim().toUpperCase());
          if (updated.getTotalAmount() != null) existing.setTotalAmount(updated.getTotalAmount());
          return purchaseRepository.save(existing);
        })
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compra no encontrada"));
  }

  @Override
  @Transactional
  public void deletePurchase(Long id) {
    if (id == null || id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id inválido");
    if (!purchaseRepository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Compra no encontrada");
    purchaseRepository.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto> validateAllOrders() {
    return orderPort.getAllOrders();
  }

  @Override
  @Transactional(readOnly = true)
  public List<com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto> validateOrdersByStatus(String status) {
    if (status == null || status.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status vacío");
    return orderPort.getOrdersByStatus(status.trim().toUpperCase());
  }
}
