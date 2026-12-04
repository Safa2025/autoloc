package com.serinity.autoloc.services;

import com.serinity.autoloc.entities.Vehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(Long idVehicule);
    void supprimerVehicule(Long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    java.util.List<com.serinity.autoloc.entities.Vehicule> rechercherParMarque(String marque);

    java.util.List<com.serinity.autoloc.entities.Vehicule> rechercherMarqueContenant(String chaine);

    java.util.List<com.serinity.autoloc.entities.Vehicule> rechercherTarifSuperieur(java.math.BigDecimal tarif);

    java.util.List<com.serinity.autoloc.entities.Vehicule> rechercherParMarqueEtStatut(String marque, com.serinity.autoloc.entities.enums.StatutVehicule statut);

    java.util.List<com.serinity.autoloc.entities.Vehicule> rechercherParStatutTriesParTarif(com.serinity.autoloc.entities.enums.StatutVehicule statut);
    java.util.List<com.serinity.autoloc.entities.Vehicule> getVehiculesByAgence(Long idAgence);}
