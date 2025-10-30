package com.example.arkapurchase.infraestructure.dto.purchase;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class PurchaseRequest {
  private Long userId;
  private List<Item> items;          
  private BigDecimal expectedTotal;  

  @Data
  public static class Item {
    private Long productId;
    private Integer qty;
    private BigDecimal price;
  }
}