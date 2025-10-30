package com.example.arkapurchase.infraestructure.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseResponseDto {

    private Long id;
    private Long clientId;
    private String itemName;
    private Integer quantity;
    private BigDecimal price;
    private LocalDateTime purchaseDate;
    private String status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private List<PurchaseItemResponseDto> items;
}
