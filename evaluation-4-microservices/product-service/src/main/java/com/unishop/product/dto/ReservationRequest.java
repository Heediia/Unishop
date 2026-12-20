package com.unishop.product.dto;

// Request body for a reservation: how many units the customer wants.
public record ReservationRequest(int quantite) {
}
