package com.serinity.autoloc.repositories;

import com.serinity.autoloc.entities.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    @org.springframework.data.jpa.repository.Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    java.util.List<Object[]> countVehiculesByAgence();}
