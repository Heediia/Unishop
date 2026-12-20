package com.unishop.order.service;

import com.unishop.order.client.ReservationRequest;
import com.unishop.order.client.ReservationResponse;
import com.unishop.order.domain.Commande;
import com.unishop.order.repository.CommandeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Order business logic: reserve stock from product-service, then save the order.
@Service
public class CommandeService {

    private final CommandeRepository repository;
    private final RestClient produitClient;

    public CommandeService(CommandeRepository repository, RestClient produitClient) {
        this.repository = repository;
        this.produitClient = produitClient;
    }

    public Commande creer(Long produitId, int quantite) {
        if (quantite <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantité invalide");
        }

        ReservationResponse reservation;
        try {
            reservation = produitClient.post()
                    .uri("/api/produits/{id}/reserver", produitId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new ReservationRequest(quantite))
                    .retrieve()
                    .body(ReservationResponse.class);
        } catch (HttpClientErrorException.Conflict e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Catalogue indisponible");
        }

        // only save the order if the reservation went through
        return repository.save(new Commande(produitId, quantite, reservation.prixUnitaire()));
    }

    public List<Commande> lister() {
        return repository.findAll();
    }
}
