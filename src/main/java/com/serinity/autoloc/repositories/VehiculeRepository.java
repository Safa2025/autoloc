package com.serinity.autoloc.repositories;

import com.serinity.autoloc.entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {


    // Scenario 1
    java.util.List<com.serinity.autoloc.entities.Vehicule> findByMarque(String marque);

    // Scenario 5
    java.util.List<com.serinity.autoloc.entities.Vehicule> findByMarqueContaining(String chaine);

    // Scenario 8
    java.util.List<com.serinity.autoloc.entities.Vehicule> findByTarifJournalierGreaterThan(java.math.BigDecimal tarif);

    // Scenario 11
    java.util.List<com.serinity.autoloc.entities.Vehicule> findByMarqueAndStatut(String marque, com.serinity.autoloc.entities.enums.StatutVehicule statut);

    // Scenario 17
    java.util.List<com.serinity.autoloc.entities.Vehicule> findByStatutOrderByTarifJournalierAsc(com.serinity.autoloc.entities.enums.StatutVehicule statut);
    @org.springframework.data.jpa.repository.Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    java.util.List<com.serinity.autoloc.entities.Vehicule> getVehiculesByAgence(@org.springframework.data.repository.query.Param("idAgence") Long idAgence);}
