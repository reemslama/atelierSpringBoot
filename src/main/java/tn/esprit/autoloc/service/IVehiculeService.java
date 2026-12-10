package tn.esprit.autoloc.service;

import tn.esprit.autoloc.DTO.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // Keywords

    // K1
    List<VehiculeResumeDTO> findByMarque(String marque);

    // K2
    List<VehiculeResumeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut
    );

    // K3
    List<VehiculeResumeDTO> findByTarif(
            BigDecimal min, BigDecimal max
    );

    // K4
    List<VehiculeResumeDTO> findByModele(String motCle);

    // K5
    List<VehiculeResumeDTO> findByCategories(
            List<CategorieVehicule> categories
    );

    // K6
    boolean existsByImmatricule(String immatricule);

    // K7
    long countByStatut(StatutVehicule statut);

    // K8
    List<VehiculeResumeDTO> findTop3();

    // K9
    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    // K10
    List<VehiculeResumeDTO> findSansAgence();


    // Jointures

    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<NbVehiculesAgenceDTO> compterParAgence();
}