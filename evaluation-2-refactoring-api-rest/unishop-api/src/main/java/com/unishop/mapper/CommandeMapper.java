package com.unishop.mapper;

import com.unishop.dto.CommandeResponseDTO;
import com.unishop.dto.LigneCommandeResponseDTO;
import com.unishop.entity.Commande;
import com.unishop.entity.LigneCommande;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/** À appeler DANS une transaction (open-in-view=false : les relations LAZY ne se chargent plus après). */
@Component
public class CommandeMapper {

    public CommandeResponseDTO toResponse(Commande c) {
        List<LigneCommandeResponseDTO> lignes = c.getLignes().stream()
                .map(this::toLigneResponse)
                .toList();
        BigDecimal total = lignes.stream()
                .map(LigneCommandeResponseDTO::sousTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new CommandeResponseDTO(c.getId(), c.getDateCommande(), c.getStatut(),
                c.getClient().getId(),
                c.getClient().getPrenom() + " " + c.getClient().getNom(),
                lignes, total);
    }

    private LigneCommandeResponseDTO toLigneResponse(LigneCommande l) {
        BigDecimal sousTotal = l.getPrixUnitaire().multiply(BigDecimal.valueOf(l.getQuantite()));
        return new LigneCommandeResponseDTO(l.getProduit().getId(), l.getProduit().getNom(),
                l.getQuantite(), l.getPrixUnitaire(), sousTotal);
    }
}
