package com.unishop.product.dto;

import java.math.BigDecimal;

// What comes back after a successful reservation: unit price and remaining stock.
public record ReservationResponse(Long produitId, int quantite, BigDecimal prixUnitaire, int stockRestant) {
}
