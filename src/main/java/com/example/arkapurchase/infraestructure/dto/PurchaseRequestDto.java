package com.example.arkapurchase.infraestructure.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseRequestDto {

    private Long id;

    @NotNull(message = "Client ID is mandatory")
    private Long clientId;

    @NotBlank(message = "Item name of the purchase is mandatory and cannot be empty")
    private String itemName;

    @NotNull(message = "Quantity of the purchase is mandatory and cannot be null")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Price of the purchase is mandatory and cannot be null")
    @Min(value = 0, message = "Price must be at least 0")
    private BigDecimal price;

    @NotNull(message = "Purchase date of the purchase is mandatory and cannot be empty")
    private LocalDateTime purchaseDate;

    @NotNull(message = "Status of the purchase is mandatory and cannot be empty")
    private String status;

    private String notes;

    @NotNull(message = "Created at of the purchase is mandatory")
    private LocalDateTime createdAt;

    @NotNull(message = "Updated at of the purchase is mandatory")
    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    @NotEmpty(message = "Items of the purchase is mandatory and cannot be empty")
    private List<PurchaseItemRequestDto> items;
}
