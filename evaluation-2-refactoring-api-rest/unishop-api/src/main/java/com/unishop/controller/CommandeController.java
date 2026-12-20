package com.unishop.controller;

import com.unishop.dto.CommandeRequestDTO;
import com.unishop.dto.CommandeResponseDTO;
import com.unishop.dto.StatutRequestDTO;
import com.unishop.service.CommandeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @GetMapping
    public List<CommandeResponseDTO> findAll() {
        return commandeService.findAll();
    }

    @GetMapping("/{id}")
    public CommandeResponseDTO findById(@PathVariable Long id) {
        return commandeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<CommandeResponseDTO> create(@Valid @RequestBody CommandeRequestDTO dto) {
        CommandeResponseDTO created = commandeService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PatchMapping("/{id}/statut")
    public CommandeResponseDTO changerStatut(@PathVariable Long id, @Valid @RequestBody StatutRequestDTO dto) {
        return commandeService.changerStatut(id, dto.statut());
    }
}
