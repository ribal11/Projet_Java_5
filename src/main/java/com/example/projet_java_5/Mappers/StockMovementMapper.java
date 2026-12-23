package com.example.projet_java_5.Mappers;

import com.example.projet_java_5.DTO.Movements.StockMovementRequestDTO;
import com.example.projet_java_5.DTO.Movements.StockMovementResponseDTO;
import com.example.projet_java_5.entites.Product;
import com.example.projet_java_5.entites.StockMovement;

public class StockMovementMapper {

    public static StockMovement toEntity(StockMovementRequestDTO dto, Product product) {
        if (dto == null) return null;
        return new StockMovement(product, dto.getMovementType(), dto.getQuantity(),
                dto.getUnitCost(), dto.getReason());
    }

    public static StockMovementResponseDTO toDTO(StockMovement movement) {
        if (movement == null) return null;
        StockMovementResponseDTO dto = new StockMovementResponseDTO();
        dto.setId(movement.getId());
        dto.setProductId(movement.getProduct().getId());
        dto.setProductName(movement.getProduct().getName());
        dto.setProductSku(movement.getProduct().getSku());
        dto.setMovementType(movement.getMovementType());
        dto.setQuantity(movement.getQuantity());
        dto.setMovementDate(movement.getMovementDate());
        dto.setReason(movement.getReason());
        dto.setUnitCost(movement.getUnitCost());
        return dto;
    }
}