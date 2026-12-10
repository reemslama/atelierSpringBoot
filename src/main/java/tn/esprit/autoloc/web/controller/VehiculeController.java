package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.DTO.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ================= DTO =================

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(
            @Valid @RequestBody VehiculeRequestDTO dto) {

        VehiculeResponseDTO response = vehiculeService.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // ================= KEYWORDS =================

    // K1 : Recherche par marque
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(
            @PathVariable String marque) {

        return vehiculeService.findByMarque(marque);
    }

    // K2 : Recherche par catégorie et statut
    @GetMapping("/recherche/categorie/{categorie}/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {

        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    // K3 : Recherche par tarif
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {

        return vehiculeService.findByTarif(min, max);
    }

    // K4 : Recherche par modèle
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(
            @PathVariable String motCle) {

        return vehiculeService.findByModele(motCle);
    }

    // K5 : Recherche par liste de catégories
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(
            @PathVariable List<CategorieVehicule> categories) {

        return vehiculeService.findByCategories(categories);
    }

    // K6 : Vérifier une immatriculation
    @GetMapping("/existe/{immatricule}")
    public boolean existsByImmatricule(
            @PathVariable String immatricule) {

        return vehiculeService.existsByImmatricule(immatricule);
    }

    // K7 : Nombre de véhicules par statut
    @GetMapping("/count/{statut}")
    public long countByStatut(
            @PathVariable StatutVehicule statut) {

        return vehiculeService.countByStatut(statut);
    }

    // K8 : Les trois véhicules les moins chers
    @GetMapping("/top3")
    public List<VehiculeResumeDTO> findTop3() {

        return vehiculeService.findTop3();
    }

    // K9 : Véhicules d'une agence
    @GetMapping("/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(
            @PathVariable Long agenceId) {

        return vehiculeService.findByAgence(agenceId);
    }

    // K10 : Véhicules sans agence
    @GetMapping("/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {

        return vehiculeService.findSansAgence();
    }


    // ================= JOINTURES JPQL =================

    // J1 : Véhicules des agences d'une ville
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(
            @PathVariable String ville) {

        return vehiculeService.findByVilleAgence(ville);
    }

    // J2 : Véhicules possédant un équipement
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(
            @PathVariable String libelle) {

        return vehiculeService.findByEquipement(libelle);
    }

    // J3 : Véhicules possédant au moins N équipements
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(
            @PathVariable long n) {

        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    // J4 : Véhicules réservés par un client
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(
            @PathVariable Long clientId) {

        return vehiculeService.findReservesParClient(clientId);
    }

    // J5 : Véhicules jamais réservés
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {

        return vehiculeService.findJamaisReserves();
    }

    // J8 : Nombre de véhicules par agence
    @GetMapping("/count-par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {

        return vehiculeService.compterParAgence();
    }
}