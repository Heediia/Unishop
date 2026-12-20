package com.unishop.order.dto;

import com.unishop.order.domain.Commande;
import com.unishop.order.domain.StatutCommande;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// What the API sends back for an order.
public record CommandeResponse(Long id, Long produitId, int quantite, BigDecimal prixUnitaire,
                               StatutCommande statut, LocalDateTime dateCreation) {

    public static CommandeResponse from(Commande c) {
        return new CommandeResponse(c.getId(), c.getProduitId(), c.getQuantite(),
                c.getPrixUnitaire(), c.getStatut(), c.getDateCreation());
    }
}
