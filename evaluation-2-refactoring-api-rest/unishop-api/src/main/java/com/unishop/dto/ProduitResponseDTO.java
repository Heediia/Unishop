package com.unishop.dto;

import java.math.BigDecimal;

public record ProduitResponseDTO(Long id, String reference, String nom, String description,
                                 BigDecimal prix, Integer stock, String categorie) { }
