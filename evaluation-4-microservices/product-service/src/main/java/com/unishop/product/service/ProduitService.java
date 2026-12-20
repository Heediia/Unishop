package com.unishop.product.service;

import com.unishop.product.domain.Produit;
import com.unishop.product.dto.ReservationResponse;
import com.unishop.product.repository.ProduitRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Catalogue business logic: list, find and reserve products.
@Service
public class ProduitService {

    private final ProduitRepository repository;

    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    public List<Produit> lister() {
        return repository.findAll();
    }

    public Produit trouver(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable"));
    }

    @Transactional
    public ReservationResponse reserver(Long id, int quantite) {
        if (quantite <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantité invalide");
        }
        Produit p = trouver(id);
        if (p.getStock() < quantite) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        }
        p.setStock(p.getStock() - quantite);
        return new ReservationResponse(p.getId(), quantite, p.getPrix(), p.getStock());
    }
}
