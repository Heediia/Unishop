package com.unishop.service;

import com.unishop.dto.CommandeRequestDTO;
import com.unishop.dto.CommandeResponseDTO;
import com.unishop.dto.LigneCommandeRequestDTO;
import com.unishop.entity.Client;
import com.unishop.entity.Commande;
import com.unishop.entity.LigneCommande;
import com.unishop.entity.Produit;
import com.unishop.entity.StatutCommande;
import com.unishop.exception.BusinessException;
import com.unishop.exception.ResourceNotFoundException;
import com.unishop.exception.StockInsuffisantException;
import com.unishop.mapper.CommandeMapper;
import com.unishop.repository.ClientRepository;
import com.unishop.repository.CommandeRepository;
import com.unishop.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;
    private final ProduitRepository produitRepository;
    private final CommandeMapper mapper;

    public CommandeService(CommandeRepository commandeRepository, ClientRepository clientRepository,
                           ProduitRepository produitRepository, CommandeMapper mapper) {
        this.commandeRepository = commandeRepository;
        this.clientRepository = clientRepository;
        this.produitRepository = produitRepository;
        this.mapper = mapper;
    }

    // Le mapping se fait ici, transaction ouverte (relations LAZY)
    @Transactional(readOnly = true)
    public List<CommandeResponseDTO> findAll() {
        return commandeRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CommandeResponseDTO findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    /** Tout réussit ou tout est annulé : si une ligne échoue, la transaction est annulée (rollback) et le stock reste intact. */
    @Transactional
    public CommandeResponseDTO create(CommandeRequestDTO dto) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id " + dto.clientId()));

        Commande commande = new Commande();
        commande.setClient(client);
        commande.setStatut(StatutCommande.EN_ATTENTE);
        commande.setDateCommande(LocalDateTime.now());

        for (LigneCommandeRequestDTO l : dto.lignes()) {
            Produit produit = produitRepository.findById(l.produitId())
                    .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id " + l.produitId()));

            if (produit.getStock() < l.quantite()) {
                throw new StockInsuffisantException("Stock insuffisant pour « " + produit.getNom()
                        + " » : demandé " + l.quantite() + ", disponible " + produit.getStock());
            }
            produit.setStock(produit.getStock() - l.quantite());

            LigneCommande ligne = new LigneCommande();
            ligne.setProduit(produit);
            ligne.setQuantite(l.quantite());
            ligne.setPrixUnitaire(produit.getPrix()); // copie du prix ACTUEL
            commande.addLigne(ligne);
        }

        return mapper.toResponse(commandeRepository.save(commande));
    }

    @Transactional
    public CommandeResponseDTO changerStatut(Long id, StatutCommande cible) {
        Commande commande = getOrThrow(id);
        StatutCommande actuel = commande.getStatut();
        if (!actuel.peutPasserA(cible)) {
            throw new BusinessException("Transition interdite : " + actuel + " -> " + cible);
        }
        if (cible == StatutCommande.ANNULEE) {
            for (LigneCommande ligne : commande.getLignes()) {
                Produit p = ligne.getProduit();
                p.setStock(p.getStock() + ligne.getQuantite()); // restitution du stock
            }
        }
        commande.setStatut(cible);
        return mapper.toResponse(commandeRepository.save(commande));
    }

    private Commande getOrThrow(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande introuvable avec l'id " + id));
    }
}
