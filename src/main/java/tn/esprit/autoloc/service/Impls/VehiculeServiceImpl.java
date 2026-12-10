package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.DTO.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.mapper.VehiculeMapper9;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository2;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.exception.DuplicateImmatriculationException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository2 vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper9 vehiculeMapper;

    // Consultation détaillée - J7
    @Override
    public VehiculeResponseDTO findById(Long id) {

        Vehicule vehicule = vehiculeRepository
                .findByIdAvecEquipements(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Véhicule introuvable : " + id
                        ));

        return vehiculeMapper.toDto(vehicule);
    }

    // Liste des véhicules
    @Override
    public List<VehiculeResumeDTO> findAll() {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findAll()
        );
    }

    // Création
    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {

        // Vérifier l'immatriculation - K6
        if (vehiculeRepository.existsByImmatricule(
                dto.immatriculation())) {

            throw new DuplicateImmatriculationException(
                    "Cette immatriculation existe déjà"
            );
        }

        // Vérifier l'agence
        Agence agence = agenceRepository
                .findById(dto.agenceId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Agence introuvable : " + dto.agenceId()
                        ));

        // DTO vers entité
        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        // Synchronisation de l'association
        vehicule.setAgence(agence);
        agence.getVehicules().add(vehicule);

        // Enregistrement
        Vehicule savedVehicule = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDto(savedVehicule);
    }


    // ================= KEYWORDS =================

    // K1
    @Override
    public List<VehiculeResumeDTO> findByMarque(String marque) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByMarque(marque)
        );
    }

    // K2
    @Override
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie,
            StatutVehicule statut) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByCategorieAndStatut(
                        categorie, statut
                )
        );
    }

    // K3
    @Override
    public List<VehiculeResumeDTO> findByTarif(
            BigDecimal min, BigDecimal max) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository
                        .findByTarifJournalierBetweenOrderByTarifJournalierAsc(
                                min, max
                        )
        );
    }

    // K4
    @Override
    public List<VehiculeResumeDTO> findByModele(String motCle) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByModeleContainingIgnoreCase(motCle)
        );
    }

    // K5
    @Override
    public List<VehiculeResumeDTO> findByCategories(
            List<CategorieVehicule> categories) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByCategorieIn(categories)
        );
    }

    // K6
    @Override
    public boolean existsByImmatricule(String immatricule) {

        return vehiculeRepository.existsByImmatricule(immatricule);
    }

    // K7
    @Override
    public long countByStatut(StatutVehicule statut) {

        return vehiculeRepository.countByStatut(statut);
    }

    // K8
    @Override
    public List<VehiculeResumeDTO> findTop3() {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findTop3ByOrderByTarifJournalierAsc()
        );
    }

    // K9
    @Override
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByAgence_IdAgence(agenceId)
        );
    }

    // K10
    @Override
    public List<VehiculeResumeDTO> findSansAgence() {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByAgenceIsNull()
        );
    }


    // ================= JOINTURES =================

    // J1
    @Override
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByVilleAgence(ville)
        );
    }

    // J2
    @Override
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByEquipement(libelle)
        );
    }

    // J3
    @Override
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findAvecAuMoinsNEquipements(n)
        );
    }

    // J4
    @Override
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findReservesParClient(clientId)
        );
    }

    // J5
    @Override
    public List<VehiculeResumeDTO> findJamaisReserves() {

        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findJamaisReserves()
        );
    }

    // J8
    @Override
    public List<NbVehiculesAgenceDTO> compterParAgence() {

        return vehiculeRepository.compterParAgence();
    }
}