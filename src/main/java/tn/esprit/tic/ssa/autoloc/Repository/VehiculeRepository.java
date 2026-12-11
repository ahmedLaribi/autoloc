package tn.esprit.tic.ssa.autoloc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tic.ssa.autoloc.entities.Vehicule;
import tn.esprit.tic.ssa.autoloc.entities.enums.StatutVehicule;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {


    List<Vehicule> findByMarque(String marque);


    List<Vehicule> findByMarqueContaining(String chaine);


    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);


    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);


    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);


    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}