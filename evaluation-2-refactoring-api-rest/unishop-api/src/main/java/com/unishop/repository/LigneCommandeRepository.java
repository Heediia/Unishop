package com.unishop.repository;

import com.unishop.entity.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {
    boolean existsByProduitId(Long produitId);
}
