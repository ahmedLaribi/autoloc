package tn.esprit.tic.ssa.autoloc.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.ssa.autoloc.entities.Vehicule;
import tn.esprit.tic.ssa.autoloc.entities.enums.StatutVehicule;
import tn.esprit.tic.ssa.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    @PostMapping("ajout" )
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }
    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> getall() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }
    @DeleteMapping("/delete/{idVehicule}")
    public void deleteById(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehiculeById(idVehicule);
    }



    @GetMapping("/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/marque-contient/{chaine}")
    public List<Vehicule> marqueContient(@PathVariable String chaine) {
        return vehiculeService.rechercherMarqueContenant(chaine);
    }

    @GetMapping("/tarif-superieur/{tarif}")
    public List<Vehicule> tarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    @GetMapping("/marque/{marque}/statut/{statut}")
    public List<Vehicule> parMarqueEtStatut(@PathVariable String marque,
                                            @PathVariable StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    @GetMapping("/disponibles/tri-tarif")
    public List<Vehicule> disponiblesTriesParTarif() {
        return vehiculeService.consulterDisponiblesTriesParTarif();
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    @GetMapping("/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
