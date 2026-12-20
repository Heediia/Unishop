package com.unishop.order.client;

// Payload we send to product-service to reserve stock (local copy of its contract).
public record ReservationRequest(int quantite) {
}
