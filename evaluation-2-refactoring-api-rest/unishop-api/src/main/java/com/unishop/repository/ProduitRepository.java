package com.unishop.repository;

import com.unishop.entity.Produit;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    boolean existsByReferenceIgnoreCase(String reference);
    boolean existsByReferenceIgnoreCaseAndIdNot(String reference, Long id);
    List<Produit> findByCategorieIgnoreCase(String categorie, Sort sort);
}
