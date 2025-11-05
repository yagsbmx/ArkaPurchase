package com.example.arkapurchase.infraestructure.dto.order;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class OrderRequestDto {
  private Long userId;
  private List<Item> items;

  @Data
  public static class Item {
    private Long productId;
    private Integer quantity;
    private BigDecimal price;
  }
}
