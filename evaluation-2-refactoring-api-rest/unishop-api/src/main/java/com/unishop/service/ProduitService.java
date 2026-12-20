package com.unishop.service;

import com.unishop.dto.ProduitRequestDTO;
import com.unishop.dto.ProduitResponseDTO;
import com.unishop.entity.Produit;
import com.unishop.exception.BusinessException;
import com.unishop.exception.ResourceNotFoundException;
import com.unishop.mapper.ProduitMapper;
import com.unishop.repository.LigneCommandeRepository;
import com.unishop.repository.ProduitRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;
    private final LigneCommandeRepository ligneCommandeRepository;
    private final ProduitMapper mapper;

    public ProduitService(ProduitRepository produitRepository,
                          LigneCommandeRepository ligneCommandeRepository,
                          ProduitMapper mapper) {
        this.produitRepository = produitRepository;
        this.ligneCommandeRepository = ligneCommandeRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ProduitResponseDTO> findAll(String categorie) {
        Sort sort = Sort.by("nom");
        List<Produit> produits = (categorie == null || categorie.isBlank())
                ? produitRepository.findAll(sort)
                : produitRepository.findByCategorieIgnoreCase(categorie, sort);
        return produits.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProduitResponseDTO findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public ProduitResponseDTO create(ProduitRequestDTO dto) {
        verifierRegles(dto);
        if (produitRepository.existsByReferenceIgnoreCase(dto.reference())) {
            throw new BusinessException("Un produit avec cette référence existe déjà");
        }
        return mapper.toResponse(produitRepository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public ProduitResponseDTO update(Long id, ProduitRequestDTO dto) {
        Produit produit = getOrThrow(id);
        verifierRegles(dto);
        if (produitRepository.existsByReferenceIgnoreCaseAndIdNot(dto.reference(), id)) {
            throw new BusinessException("Un produit avec cette référence existe déjà");
        }
        mapper.copy(dto, produit);
        return mapper.toResponse(produitRepository.save(produit));
    }

    @Transactional
    public void delete(Long id) {
        Produit produit = getOrThrow(id);
        if (ligneCommandeRepository.existsByProduitId(id)) {
            throw new BusinessException("Impossible de supprimer un produit déjà commandé");
        }
        produitRepository.delete(produit);
    }

    private void verifierRegles(ProduitRequestDTO dto) {
        if (dto.prix() == null || dto.prix().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Le prix doit être strictement supérieur à 0");
        }
        if (dto.stock() == null || dto.stock() < 0) {
            throw new BusinessException("Le stock doit être supérieur ou égal à 0");
        }
    }

    private Produit getOrThrow(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id " + id));
    }
}
