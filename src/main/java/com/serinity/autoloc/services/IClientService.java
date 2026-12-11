package com.serinity.autoloc.services;

import com.serinity.autoloc.dto.ClientRequestDto;
import com.serinity.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto modifierClient(Long idClient, ClientRequestDto dto);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClientById(Long idClient);
    void supprimerClient(Long idClient);
    List<Object[]> countReservationsByClient();
}