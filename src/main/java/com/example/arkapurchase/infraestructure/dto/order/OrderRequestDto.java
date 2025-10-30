package com.example.arkapurchase.infraestructure.dto.order;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequestDto {
  private Long userId;
  private List<Item> items;

  @Data
  public static class Item {
    private Long productId;
    private Integer qty;
    private BigDecimal price;
  }
}