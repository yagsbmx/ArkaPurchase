package com.example.arkapurchase.infraestructure.mapper;

import org.springframework.stereotype.Component;
import com.example.arkapurchase.domain.model.PurchaseItem;
import com.example.arkapurchase.infraestructure.adapter.persistence.entity.PurchaseItemEntity;
import com.example.arkapurchase.infraestructure.dto.PurchaseItemRequestDto;
import com.example.arkapurchase.infraestructure.dto.PurchaseItemResponseDto;

@Component
public class PurchaseItemMapper {

    public PurchaseItem toDomain(PurchaseItemEntity entity) {
        return new PurchaseItem(
            entity.getProductId(),
            entity.getQuantity(),
            entity.getPrice(),
            entity.getTotalAmount(),
            entity.getStatus()
        );
    }

    public PurchaseItemEntity toEntity(PurchaseItem item) {
        return PurchaseItemEntity.builder()
                .productId(item.getProductId())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .totalAmount(item.getTotalAmount())
                .status(item.getStatus())
                .build();
    }

    public PurchaseItem requestToDomain(PurchaseItemRequestDto requestDto) {
        return new PurchaseItem(
            requestDto.getProductId(),
            requestDto.getQuantity(),
            requestDto.getPrice(),
            requestDto.getTotal(),
            requestDto.getStatus()
        );
    }

    public PurchaseItemResponseDto toResponseDto(PurchaseItem item) {
        return new PurchaseItemResponseDto(
            item.getProductId(),
            item.getQuantity(),
            item.getPrice(),
            item.getTotalAmount(),
            item.getStatus()
        );
    }
}
