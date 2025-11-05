package com.example.arkapurchase.infraestructure.adapter.web.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.domain.ports.in.PurchaseUseCase;
import com.example.arkapurchase.infraestructure.dto.PurchaseRequestDto;
import com.example.arkapurchase.infraestructure.dto.PurchaseResponseDto;
import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;
import com.example.arkapurchase.infraestructure.mapper.PurchaseMapper;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/purchases")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"})
@RequiredArgsConstructor
public class PurchaseController {

  private final PurchaseUseCase useCase;
  private final PurchaseMapper mapper;

  @GetMapping("/ping")
  public ResponseEntity<String> ping() {
    return ResponseEntity.ok("purchase ok");
  }

  @PostMapping
  public ResponseEntity<PurchaseResponseDto> create(@Valid @RequestBody PurchaseRequestDto req) {
    Purchase created = useCase.createPurchase(mapper.requestToDomain(req));
    return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(created));
  }

  @PostMapping("/checkout/{userId}")
  public ResponseEntity<Map<String, Object>> checkout(@PathVariable("userId") Long userId) {
    Purchase purchase = useCase.checkoutFromCart(userId);
    return ResponseEntity.ok(Map.of(
        "message", "Compra realizada exitosamente",
        "purchaseId", purchase.getId(),
        "orderId", purchase.getOrderId(),
        "status", purchase.getStatus(),
        "totalAmount", purchase.getTotalAmount()
    ));
  }

  @GetMapping
  public ResponseEntity<List<PurchaseResponseDto>> list() {
    List<PurchaseResponseDto> response = useCase.getAllPurchases()
        .stream().map(mapper::toResponseDto).toList();
    return ResponseEntity.ok(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PurchaseResponseDto> get(@PathVariable Long id) {
    return useCase.getPurchaseById(id)
        .map(mapper::toResponseDto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/status/{status}")
  public ResponseEntity<List<PurchaseResponseDto>> listByStatus(@PathVariable String status) {
    var list = useCase.getPurchasesByStatus(status).stream()
        .map(mapper::toResponseDto).toList();
    return ResponseEntity.ok(list);
  }

  @PutMapping("/{id}")
  public ResponseEntity<PurchaseResponseDto> update(@PathVariable Long id, @Valid @RequestBody PurchaseRequestDto req) {
    Purchase updated = useCase.updatePurchase(id, mapper.requestToDomain(req));
    return ResponseEntity.ok(mapper.toResponseDto(updated));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    useCase.deletePurchase(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/orders")
  public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
    return ResponseEntity.ok(useCase.validateAllOrders());
  }

  @GetMapping("/orders/status/{status}")
  public ResponseEntity<List<OrderResponseDto>> getOrdersByStatus(@PathVariable String status) {
    return ResponseEntity.ok(useCase.validateOrdersByStatus(status));
  }
}
