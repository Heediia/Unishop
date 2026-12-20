package com.unishop.dto;

import java.math.BigDecimal;

public record LigneCommandeResponseDTO(Long produitId, String produitNom, Integer quantite,
                                       BigDecimal prixUnitaire, BigDecimal sousTotal) { }
