package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class StockMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockMovementId;
    private String movementType;

    public Long getStockMovementId() { return stockMovementId; }
    public void setStockMovementId(Long stockMovementId) { this.stockMovementId = stockMovementId; }
    public String getMovementType() { return movementType; }
    public void setMovementType(String movementType) { this.movementType = movementType; }
}
