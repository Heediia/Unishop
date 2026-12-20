package com.unishop.controller;

import com.unishop.dto.ProduitRequestDTO;
import com.unishop.dto.ProduitResponseDTO;
import com.unishop.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<ProduitResponseDTO> findAll(@RequestParam(required = false) String categorie) {
        return produitService.findAll(categorie);
    }

    @GetMapping("/{id}")
    public ProduitResponseDTO findById(@PathVariable Long id) {
        return produitService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ProduitResponseDTO> create(@Valid @RequestBody ProduitRequestDTO dto) {
        ProduitResponseDTO created = produitService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ProduitResponseDTO update(@PathVariable Long id, @Valid @RequestBody ProduitRequestDTO dto) {
        return produitService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produitService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
