package com.unishop.service;

import com.unishop.dto.ClientRequestDTO;
import com.unishop.dto.ClientResponseDTO;
import com.unishop.entity.Client;
import com.unishop.exception.BusinessException;
import com.unishop.exception.ResourceNotFoundException;
import com.unishop.mapper.ClientMapper;
import com.unishop.repository.ClientRepository;
import com.unishop.repository.CommandeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final CommandeRepository commandeRepository;
    private final ClientMapper mapper;

    public ClientService(ClientRepository clientRepository, CommandeRepository commandeRepository,
                         ClientMapper mapper) {
        this.clientRepository = clientRepository;
        this.commandeRepository = commandeRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ClientResponseDTO> findAll() {
        return clientRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ClientResponseDTO findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    @Transactional
    public ClientResponseDTO create(ClientRequestDTO dto) {
        if (clientRepository.existsByEmailIgnoreCase(dto.email())) {
            throw new BusinessException("Un client avec cet email existe déjà");
        }
        Client saved = clientRepository.save(mapper.toEntity(dto));
        return mapper.toResponse(saved);
    }

    @Transactional
    public ClientResponseDTO update(Long id, ClientRequestDTO dto) {
        Client client = getOrThrow(id);
        if (clientRepository.existsByEmailIgnoreCaseAndIdNot(dto.email(), id)) {
            throw new BusinessException("Un client avec cet email existe déjà");
        }
        mapper.copy(dto, client);
        return mapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public void delete(Long id) {
        Client client = getOrThrow(id);
        if (commandeRepository.existsByClientId(id)) {
            throw new BusinessException("Impossible de supprimer un client qui a des commandes");
        }
        clientRepository.delete(client);
    }

    private Client getOrThrow(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id " + id));
    }
}
