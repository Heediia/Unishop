package com.unishop.dto;

import com.unishop.entity.StatutCommande;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record CommandeResponseDTO(Long id, LocalDateTime dateCommande, StatutCommande statut,
                                  Long clientId, String clientNom,
                                  List<LigneCommandeResponseDTO> lignes, BigDecimal total) { }
