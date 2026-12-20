package com.unishop.order.repository;

import com.unishop.order.domain.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

// Order data access — the basic CRUD comes free from Spring Data JPA.
public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
