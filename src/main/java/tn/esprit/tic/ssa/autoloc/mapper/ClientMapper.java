package tn.esprit.tic.ssa.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tic.ssa.autoloc.dto.*;
import tn.esprit.tic.ssa.autoloc.entities.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toDto(Client client);
}