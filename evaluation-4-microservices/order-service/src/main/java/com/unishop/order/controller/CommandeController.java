package com.unishop.order.controller;

import com.unishop.order.dto.CommandeRequest;
import com.unishop.order.dto.CommandeResponse;
import com.unishop.order.service.CommandeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST endpoints for creating and listing orders.
@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeResponse creer(@RequestBody CommandeRequest request) {
        return CommandeResponse.from(service.creer(request.produitId(), request.quantite()));
    }

    @GetMapping
    public List<CommandeResponse> lister() {
        return service.lister().stream().map(CommandeResponse::from).toList();
    }
}
