package com.unishop.product.dto;

import com.unishop.product.domain.Produit;
import java.math.BigDecimal;

// What the API sends back for a product (keeps the entity internal).
public record ProduitResponse(Long id, String reference, String nom, BigDecimal prix, int stock) {

    public static ProduitResponse from(Produit p) {
        return new ProduitResponse(p.getId(), p.getReference(), p.getNom(), p.getPrix(), p.getStock());
    }
}
