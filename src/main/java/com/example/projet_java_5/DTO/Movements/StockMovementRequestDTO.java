package com.example.projet_java_5.DTO.Movements;

import com.example.projet_java_5.enums.MovementType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class StockMovementRequestDTO {

    @NotNull(message = "Le produit est obligatoire")
    private Long productId;

    @NotNull(message = "Le type de mouvement est obligatoire (IN ou OUT)")
    private MovementType movementType;

    @Min(value = 1, message = "La quantité doit être au moins 1")
    private int quantity;

    @Size(max = 255, message = "La raison ne doit pas dépasser 255 caractères")
    private String reason;

    @DecimalMin(value = "0.0", inclusive = false, message = "Le coût unitaire doit être supérieur à 0")
    private BigDecimal unitCost;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public MovementType getMovementType() { return movementType; }
    public void setMovementType(MovementType movementType) { this.movementType = movementType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public BigDecimal getUnitCost() { return unitCost; }
    public void setUnitCost(BigDecimal unitCost) { this.unitCost = unitCost; }
}