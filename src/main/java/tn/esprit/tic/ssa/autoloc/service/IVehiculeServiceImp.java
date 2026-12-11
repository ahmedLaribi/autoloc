package tn.esprit.tic.ssa.autoloc.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.tic.ssa.autoloc.Repository.VehiculeRepository;
import tn.esprit.tic.ssa.autoloc.entities.Vehicule;
import tn.esprit.tic.ssa.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class IVehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule consulterVehiculeById(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public void supprimerVehiculeById(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }




    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    @Override
    public List<Vehicule> consulterDisponiblesTriesParTarif() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }


    @Scheduled(initialDelay = 5000, fixedRate = 60000)
public void actualiserEtatVehicules() {
    List<Vehicule> vehicules = vehiculeRepository.findAll();
    log.info("[ACTUALISATION] Nombre total de véhicules : {}", vehicules.size());
    log.info("[ACTUALISATION] Date et heure : {}", LocalDateTime.now().format(FORMAT));
}

// Question 3 : tous les lundis à 09h00
@Scheduled(cron = "0 * * * * *")
public void genererRapportVehicules()  {
    List<Vehicule> vehicules = vehiculeRepository.findAll();
    int total = vehicules.size();
    log.info("========== RAPPORT HEBDOMADAIRE DES VÉHICULES ==========");
    log.info("Nombre total de véhicules : {}", total);
    log.info("Généré le : {}", LocalDateTime.now().format(FORMAT));
    log.info("========================================================");
}

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}
