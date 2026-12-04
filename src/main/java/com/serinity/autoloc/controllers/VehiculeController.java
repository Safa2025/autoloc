package com.serinity.autoloc.controllers;

import com.serinity.autoloc.entities.Vehicule;
import com.serinity.autoloc.services.IVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @DeleteMapping("/supprimer/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @GetMapping("/getbyId/{idVehicule}")
    public Vehicule consulterVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> consulterVehicules() {
        return vehiculeService.consulterVehicules();
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Scenario 1
    @GetMapping("/marque/{marque}")
    public java.util.List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scenario 5
    @GetMapping("/marque-contient/{chaine}")
    public java.util.List<Vehicule> marqueContient(@PathVariable String chaine) {
        return vehiculeService.rechercherMarqueContenant(chaine);
    }

    // Scenario 8
    @GetMapping("/tarif-superieur/{tarif}")
    public java.util.List<Vehicule> tarifSuperieur(@PathVariable java.math.BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    // Scenario 11
    @GetMapping("/marque/{marque}/statut/{statut}")
    public java.util.List<Vehicule> parMarqueEtStatut(@PathVariable String marque, @PathVariable com.serinity.autoloc.entities.enums.StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    // Scenario 17
    @GetMapping("/statut/{statut}/tri-tarif")
    public java.util.List<Vehicule> statutTriesParTarif(@PathVariable com.serinity.autoloc.entities.enums.StatutVehicule statut) {
        return vehiculeService.rechercherParStatutTriesParTarif(statut);
    }
    @GetMapping("/agence/{idAgence}")
    public java.util.List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }}
