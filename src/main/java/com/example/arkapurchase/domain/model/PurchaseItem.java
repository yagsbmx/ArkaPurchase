package com.example.arkapurchase.domain.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseItem {

    private Long productId;   
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;  
    private String status;

    public void calculateTotal() {
        if (price != null && quantity != null) {
            this.totalAmount = price.multiply(BigDecimal.valueOf(quantity));
        }
    }
}

