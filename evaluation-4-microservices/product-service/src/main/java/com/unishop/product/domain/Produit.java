package com.unishop.product.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

// A catalogue product, mapped to the "produit" table.
@Entity
@Table(name = "produit")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private String nom;
    private BigDecimal prix;
    private int stock;

    protected Produit() {
    }

    public Long getId() { return id; }
    public String getReference() { return reference; }
    public String getNom() { return nom; }
    public BigDecimal getPrix() { return prix; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
}
