package tn.esprit.tic.ssa.autoloc.service;

import tn.esprit.tic.ssa.autoloc.entities.Vehicule;
import tn.esprit.tic.ssa.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(Long idVehicule);
    void supprimerVehiculeById(Long idVehicule);


    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherMarqueContenant(String chaine);
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> consulterDisponiblesTriesParTarif();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();
}
