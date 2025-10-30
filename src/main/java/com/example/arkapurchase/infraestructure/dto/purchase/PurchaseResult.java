package com.example.arkapurchase.infraestructure.dto.purchase;

import com.example.arkapurchase.infraestructure.dto.order.OrderResponseDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
public class PurchaseResult {
  private UUID purchaseId;
  private String status;             
  private Instant createdAt;
  private OrderResponseDto order;   
}