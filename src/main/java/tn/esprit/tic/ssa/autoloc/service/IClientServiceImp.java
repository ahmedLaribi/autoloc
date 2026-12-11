package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.tic.ssa.autoloc.Repository.ClientRepository;
import tn.esprit.tic.ssa.autoloc.entities.Client;
import tn.esprit.tic.ssa.autoloc.dto.*;
import tn.esprit.tic.ssa.autoloc.mapper.ClientMapper;

import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {

        Client client = clientMapper.toEntity(dto);

        Client savedClient = clientRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> consulterClients() {
        return clientRepository.findAll();
    }

    @Override
    public ClientResponseDto consulterClientById(Long idClient) {

        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client introuvable"
                ));

        return clientMapper.toDto(client);
    }

    @Override
    public void supprimerClientById(Long idClient) {
        clientRepository.deleteById(idClient);
    }
}