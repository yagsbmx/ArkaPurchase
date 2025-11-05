package com.example.arkapurchase.infraestructure.dto.cart;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class CartResponseDto {
    private Long userId;
    private List<CartItemResponseDto> items;
    private BigDecimal totalAmount;
}
