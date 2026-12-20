package com.unishop.mapper;

import com.unishop.dto.ProduitRequestDTO;
import com.unishop.dto.ProduitResponseDTO;
import com.unishop.entity.Produit;
import org.springframework.stereotype.Component;

@Component
public class ProduitMapper {

    public Produit toEntity(ProduitRequestDTO dto) {
        Produit p = new Produit();
        copy(dto, p);
        return p;
    }

    public void copy(ProduitRequestDTO dto, Produit p) {
        p.setReference(dto.reference());
        p.setNom(dto.nom());
        p.setDescription(dto.description());
        p.setPrix(dto.prix());
        p.setStock(dto.stock());
        p.setCategorie(dto.categorie());
    }

    public ProduitResponseDTO toResponse(Produit p) {
        return new ProduitResponseDTO(p.getId(), p.getReference(), p.getNom(), p.getDescription(),
                p.getPrix(), p.getStock(), p.getCategorie());
    }
}
