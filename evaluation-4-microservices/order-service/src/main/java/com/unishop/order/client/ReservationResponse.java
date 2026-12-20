package com.unishop.order.client;

import java.math.BigDecimal;

// What product-service sends back after a reservation.
public record ReservationResponse(Long produitId, int quantite, BigDecimal prixUnitaire, int stockRestant) {
}
