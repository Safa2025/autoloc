package com.serinity.autoloc.services.impl;

import com.serinity.autoloc.dto.ClientRequestDto;
import com.serinity.autoloc.dto.ClientResponseDto;
import com.serinity.autoloc.entities.Client;
import com.serinity.autoloc.mapper.ClientMapper;
import com.serinity.autoloc.repositories.ClientRepository;
import com.serinity.autoloc.services.IClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        if (dto.getEmail() != null && dto.getEmail().isBlank()) dto.setEmail(null);
        if (dto.getTelephone() != null && dto.getTelephone().isBlank()) dto.setTelephone(null);
        Client client = clientMapper.toEntity(dto);
        client.setDateInscription(LocalDate.now());
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public ClientResponseDto modifierClient(Long idClient, ClientRequestDto dto) {
        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + idClient));
        clientMapper.updateEntity(dto, client);
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClientById(Long idClient) {
        return clientRepository.findById(idClient)
                .map(clientMapper::toResponseDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + idClient));
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepository.countReservationsByClient();
    }
}