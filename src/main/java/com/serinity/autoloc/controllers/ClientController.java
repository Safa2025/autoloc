package com.serinity.autoloc.controllers;

import com.serinity.autoloc.dto.ClientRequestDto;
import com.serinity.autoloc.dto.ClientResponseDto;
import com.serinity.autoloc.services.IClientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("client")
public class ClientController {
    private final IClientService clientService;

    @PostMapping("/ajouter")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClient(dto);
    }

    @GetMapping("/getbyId/{idClient}")
    public ClientResponseDto consulterClientById(@PathVariable Long idClient) {
        return clientService.consulterClientById(idClient);
    }

    @GetMapping
    public List<ClientResponseDto> consulterClients() {
        return clientService.consulterClients();
    }

    @PutMapping("/modifier/{idClient}")
    public ClientResponseDto modifierClient(@PathVariable Long idClient, @Valid @RequestBody ClientRequestDto dto) {
        return clientService.modifierClient(idClient, dto);
    }

    @DeleteMapping("/supprimer/{idClient}")
    public void supprimerClient(@PathVariable Long idClient) {
        clientService.supprimerClient(idClient);
    }

    @GetMapping("/count-reservations")
    public List<Object[]> countReservationsByClient() {
        return clientService.countReservationsByClient();
    }
}