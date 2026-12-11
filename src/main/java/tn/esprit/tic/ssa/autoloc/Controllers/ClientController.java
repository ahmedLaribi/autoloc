package tn.esprit.tic.ssa.autoloc.Controllers;

import lombok.AllArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.entities.Client;
import tn.esprit.tic.ssa.autoloc.dto.*;
import tn.esprit.tic.ssa.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping({"/api/clients", "/client"})
public class ClientController {

    private final IClientService clientService;

    @PostMapping({"", "/ajout"})
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClient(
            @Valid @RequestBody ClientRequestDto client) {

        return clientService.ajouterClient(client);
    }

    @PutMapping
    public Client modifierClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }

    @GetMapping
    public List<Client> getall() {
        return clientService.consulterClients();
    }

    @GetMapping({"/{idClient}", "/getById/{idClient}"})
    public ClientResponseDto getClientById(
            @PathVariable Long idClient) {

        return clientService.consulterClientById(idClient);
    }

    @DeleteMapping("/delete/{idClient}")
    public void deleteById(@PathVariable Long idClient) {
        clientService.supprimerClientById(idClient);
    }
}