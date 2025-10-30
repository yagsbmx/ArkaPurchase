package com.example.arkapurchase.infraestructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseItemResponseDto {

    private Long productId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal total;
    private String status;
}
