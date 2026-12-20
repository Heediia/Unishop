package com.unishop.product.controller;

import com.unishop.product.dto.ProduitResponse;
import com.unishop.product.dto.ReservationRequest;
import com.unishop.product.dto.ReservationResponse;
import com.unishop.product.service.ProduitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST endpoints for browsing products and reserving stock.
@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProduitResponse> lister() {
        return service.lister().stream().map(ProduitResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ProduitResponse trouver(@PathVariable Long id) {
        return ProduitResponse.from(service.trouver(id));
    }

    @PostMapping("/{id}/reserver")
    public ReservationResponse reserver(@PathVariable Long id, @RequestBody ReservationRequest request) {
        return service.reserver(id, request.quantite());
    }
}
