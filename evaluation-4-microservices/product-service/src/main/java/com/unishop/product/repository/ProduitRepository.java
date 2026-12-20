package com.unishop.product.repository;

import com.unishop.product.domain.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

// Product data access — the basic CRUD comes free from Spring Data JPA.
public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
