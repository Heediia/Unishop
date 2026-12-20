package com.unishop.dto;

import com.unishop.entity.StatutCommande;
import jakarta.validation.constraints.NotNull;

public record StatutRequestDTO(
        @NotNull(message = "Le statut est obligatoire")
        StatutCommande statut) { }
