package com.unishop.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LigneCommandeRequestDTO(
        @NotNull(message = "Le produit est obligatoire")
        Long produitId,

        @NotNull(message = "La quantité est obligatoire")
        @Positive(message = "La quantité doit être strictement positive")
        Integer quantite) { }
