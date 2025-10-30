package com.example.arkapurchase.infraestructure.mapper;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.util.stream.Collectors;

import com.example.arkapurchase.domain.model.Purchase;
import com.example.arkapurchase.infraestructure.adapter.persistence.entity.PurchaseEntity;
import com.example.arkapurchase.infraestructure.adapter.persistence.entity.PurchaseItemEntity;
import com.example.arkapurchase.infraestructure.dto.PurchaseRequestDto;
import com.example.arkapurchase.infraestructure.dto.PurchaseResponseDto;

@Component
@RequiredArgsConstructor
public class PurchaseMapper {

    private final PurchaseItemMapper purchaseItemMapper;

    public Purchase toDomain(PurchaseEntity entity) {
        if (entity == null) return null;

        Purchase purchase = Purchase.builder()
                .id(entity.getId())
                .clientId(entity.getClientId())
                .itemName(entity.getItemName())
                .quantity(entity.getQuantity())
                .price(entity.getPrice())
                .purchaseDate(entity.getPurchaseDate())
                .status(entity.getStatus())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .deletedAt(entity.getDeletedAt())
                .build();

        if (entity.getItems() != null && !entity.getItems().isEmpty()) {
            purchase.setItems(
                entity.getItems().stream()
                    .map(purchaseItemMapper::toDomain)
                    .collect(Collectors.toList())
            );
        }
        return purchase;
    }

    public PurchaseEntity toEntity(Purchase purchase) {
        if (purchase == null) return null;

        PurchaseEntity entity = PurchaseEntity.builder()
                .id(purchase.getId())
                .clientId(purchase.getClientId())
                .itemName(purchase.getItemName())
                .quantity(purchase.getQuantity())
                .price(purchase.getPrice())
                .purchaseDate(purchase.getPurchaseDate())
                .status(purchase.getStatus())
                .notes(purchase.getNotes())
                .createdAt(purchase.getCreatedAt())
                .updatedAt(purchase.getUpdatedAt())
                .deletedAt(purchase.getDeletedAt())
                .build();

        if (purchase.getItems() != null && !purchase.getItems().isEmpty()) {
            purchase.getItems().forEach(item -> {
                PurchaseItemEntity itemEntity = purchaseItemMapper.toEntity(item);
                entity.addItem(itemEntity);
            });
        }
        return entity;
    }

    public Purchase requestToDomain(PurchaseRequestDto requestDto) {
        if (requestDto == null) return null;

        Purchase purchase = Purchase.builder()
                .id(requestDto.getId())
                .clientId(requestDto.getClientId())
                .itemName(requestDto.getItemName())
                .quantity(requestDto.getQuantity())
                .price(requestDto.getPrice())
                .purchaseDate(requestDto.getPurchaseDate())
                .status(requestDto.getStatus())
                .notes(requestDto.getNotes())
                .createdAt(requestDto.getCreatedAt())
                .updatedAt(requestDto.getUpdatedAt())
                .deletedAt(requestDto.getDeletedAt())
                .build();

        if (requestDto.getItems() != null && !requestDto.getItems().isEmpty()) {
            purchase.setItems(
                requestDto.getItems().stream()
                    .map(purchaseItemMapper::requestToDomain)
                    .collect(Collectors.toList())
            );
        }
        return purchase;
    }

    public PurchaseResponseDto toResponseDto(Purchase purchase) {
        if (purchase == null) return null;

        PurchaseResponseDto dto = new PurchaseResponseDto();
        dto.setId(purchase.getId());
        dto.setClientId(purchase.getClientId());
        dto.setItemName(purchase.getItemName());
        dto.setQuantity(purchase.getQuantity());
        dto.setPrice(purchase.getPrice());
        dto.setPurchaseDate(purchase.getPurchaseDate());
        dto.setStatus(purchase.getStatus());
        dto.setNotes(purchase.getNotes());
        dto.setCreatedAt(purchase.getCreatedAt());
        dto.setUpdatedAt(purchase.getUpdatedAt());
        dto.setDeletedAt(purchase.getDeletedAt());

        if (purchase.getItems() != null && !purchase.getItems().isEmpty()) {
            dto.setItems(
                purchase.getItems().stream()
                    .map(purchaseItemMapper::toResponseDto)
                    .collect(Collectors.toList())
            );
        }
        return dto;
    }
}
