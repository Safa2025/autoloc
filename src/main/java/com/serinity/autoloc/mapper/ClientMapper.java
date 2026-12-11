package com.serinity.autoloc.mapper;

import com.serinity.autoloc.dto.ClientRequestDto;
import com.serinity.autoloc.dto.ClientResponseDto;
import com.serinity.autoloc.entities.Client;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toResponseDto(Client client);

    List<ClientResponseDto> toResponseDtoList(List<Client> clients);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientRequestDto dto, @MappingTarget Client client);
}