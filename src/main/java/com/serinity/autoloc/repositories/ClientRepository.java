package com.serinity.autoloc.repositories;

import com.serinity.autoloc.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    @org.springframework.data.jpa.repository.Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    java.util.List<Object[]> countReservationsByClient();}
