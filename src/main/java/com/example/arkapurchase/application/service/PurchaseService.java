package com.example.arkapurchase.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.domain.ports.in.PurchaseUseCase;
import com.example.arkapurchase.domain.ports.out.PurchaseRepositoryPort;
import com.example.arkapurchase.domain.ports.out.OrderPort;
import com.example.arkapurchase.domain.ports.out.UserPort;
import com.example.arkapurchase.infraestructure.dto.order.OrderRequestDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PurchaseService implements PurchaseUseCase {

    private final PurchaseRepositoryPort purchaseRepositoryPort;
    private final OrderPort orderPort;
    private final UserPort userPort;

    @Override
    public Purchase createPurchase(Purchase purchase) {
        if (purchase == null) {
            throw new IllegalArgumentException("Purchase cannot be null");
        }
        if (purchase.getClientId() == null) {
            throw new IllegalArgumentException("clientId cannot be null");
        }
        if (purchase.getItems() == null || purchase.getItems().isEmpty()) {
            throw new IllegalArgumentException("Purchase must have at least one item");
        }

        userPort.findById(purchase.getClientId())
                .filter(u -> u.isActive())
                .orElseThrow(() -> new IllegalArgumentException("User not found or inactive: " + purchase.getClientId()));

        purchase.setCreatedAt(LocalDateTime.now());
        purchase.setUpdatedAt(LocalDateTime.now());

        OrderRequestDto orderReq = new OrderRequestDto();
        orderReq.setUserId(purchase.getClientId());
        orderReq.setItems(
            purchase.getItems().stream().map(i -> {
                OrderRequestDto.Item it = new OrderRequestDto.Item();
                it.setProductId(i.getProductId());
                it.setQty(i.getQuantity());
                it.setPrice(i.getPrice() != null ? i.getPrice() : BigDecimal.ZERO);
                return it;
            }).collect(Collectors.toList())
        );

        OrderResponseDto createdOrder = orderPort.createOrder(orderReq);

        Purchase savedPurchase = purchaseRepositoryPort.save(purchase);
        log.info("Created new purchase with ID: {}, orderId: {}", savedPurchase.getId(), createdOrder != null ? createdOrder.getId() : null);
        return savedPurchase;
    }

    @Override
    public Purchase updatePurchase(Long id, Purchase purchase) {
        if (purchase == null) {
            throw new IllegalArgumentException("Purchase cannot be null");
        }
        Purchase existingPurchase = purchaseRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase not found with id: " + id));

        existingPurchase.setClientId(purchase.getClientId());
        existingPurchase.setItemName(purchase.getItemName());
        existingPurchase.setQuantity(purchase.getQuantity());
        existingPurchase.setPrice(purchase.getPrice());
        existingPurchase.setPurchaseDate(purchase.getPurchaseDate());
        existingPurchase.setStatus(purchase.getStatus());
        existingPurchase.setNotes(purchase.getNotes());
        existingPurchase.setUpdatedAt(LocalDateTime.now());

        if (purchase.getItems() != null) {
            existingPurchase.getItems().clear();
            existingPurchase.getItems().addAll(purchase.getItems());
        }
        return purchaseRepositoryPort.save(existingPurchase);
    }

    @Override
    public void deletePurchase(Long id) {
        Purchase existingPurchase = purchaseRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase not found with id: " + id));
        purchaseRepositoryPort.delete(existingPurchase.getId());
        log.info("Deleted purchase with ID: {}", id);
    }

    @Override
    public List<Purchase> getPurchasesByStatus(String status) {
        Iterable<Purchase> iterable = purchaseRepositoryPort.findByStatus(status);
        List<Purchase> purchases = StreamSupport.stream(iterable.spliterator(), false)
                .collect(Collectors.toList());
        log.info("Retrieved {} purchases with status '{}'", purchases.size(), status);
        return purchases;
    }

    @Override
    public Optional<Purchase> getPurchaseById(Long id) {
        return purchaseRepositoryPort.findById(id)
                .map(purchase -> {
                    log.info("Retrieved purchase with ID: {}", id);
                    return purchase;
                });
    }

    @Override
    public List<Purchase> getAllPurchases() {
        Iterable<Purchase> iterable = purchaseRepositoryPort.findAll();
        List<Purchase> purchases = StreamSupport.stream(iterable.spliterator(), false)
                .collect(Collectors.toList());
        log.info("Retrieved {} purchases from repository", purchases.size());
        return purchases;
    }
}
