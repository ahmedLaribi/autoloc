package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.entities.Client;
import tn.esprit.tic.ssa.autoloc.dto.*;
import java.util.List;

public interface IClientService {

    ClientResponseDto ajouterClient(ClientRequestDto client);

    Client modifierClient(Client client);

    List<Client> consulterClients();

    ClientResponseDto consulterClientById(Long idClient);

    void supprimerClientById(Long idClient);
}