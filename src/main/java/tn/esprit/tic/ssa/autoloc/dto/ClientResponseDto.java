package tn.esprit.tic.ssa.autoloc.dto;

import lombok.Data;

@Data
public class ClientResponseDto {

    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;
}