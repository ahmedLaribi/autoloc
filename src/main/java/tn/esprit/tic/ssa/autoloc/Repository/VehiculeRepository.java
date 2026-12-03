package tn.esprit.tic.ssa.autoloc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tic.ssa.autoloc.entities.Vehicule;
import tn.esprit.tic.ssa.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {


    List<Vehicule> findByMarque(String marque);


    List<Vehicule> findByMarqueContaining(String chaine);


    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);


    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);


    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}