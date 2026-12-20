package com.unishop.order.dto;

// Request body for placing a new order.
public record CommandeRequest(Long produitId, int quantite) {
}
