package com.unishop.mapper;

import com.unishop.dto.ClientRequestDTO;
import com.unishop.dto.ClientResponseDTO;
import com.unishop.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequestDTO dto) {
        Client client = new Client();
        copy(dto, client);
        return client;
    }

    public void copy(ClientRequestDTO dto, Client client) {
        client.setNom(dto.nom());
        client.setPrenom(dto.prenom());
        client.setEmail(dto.email());
        client.setTelephone(dto.telephone());
    }

    public ClientResponseDTO toResponse(Client c) {
        return new ClientResponseDTO(c.getId(), c.getNom(), c.getPrenom(), c.getEmail(), c.getTelephone());
    }
}
