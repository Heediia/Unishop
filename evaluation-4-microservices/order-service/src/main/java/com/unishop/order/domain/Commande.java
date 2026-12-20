package com.unishop.order.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// An order row — it only keeps the product id, never a Product object.
@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // we only keep the product id — never the whole Produit object
    @Column(name = "produit_id")
    private Long produitId;

    private int quantite;

    @Column(name = "prix_unitaire")
    private BigDecimal prixUnitaire;

    @Enumerated(EnumType.STRING)
    private StatutCommande statut;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    protected Commande() {
    }

    public Commande(Long produitId, int quantite, BigDecimal prixUnitaire) {
        this.produitId = produitId;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.statut = StatutCommande.CONFIRMEE;
        this.dateCreation = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getProduitId() { return produitId; }
    public int getQuantite() { return quantite; }
    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
    public StatutCommande getStatut() { return statut; }
    public LocalDateTime getDateCreation() { return dateCreation; }
}
