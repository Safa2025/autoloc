package com.serinity.autoloc.repositories;

import com.serinity.autoloc.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @org.springframework.data.jpa.repository.Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    java.util.List<com.serinity.autoloc.entities.Reservation> getReservationsByClient(@org.springframework.data.repository.query.Param("idClient") Long idClient);}
