package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.IVehicule;

import java.math.BigDecimal;
import java.util.List;
//simple loging f for java
@Slf4j //on void la permission pour afficher des choses au log (tracabilité)
@Service
@RequiredArgsConstructor // injecter la dépondance (le whiling )
public class VehiculeServices implements IVehicule {
    private final IVehiculeRepository iVehiculeRepository;// bel final
    private final IAgenceRepository iAgenceRepository;
    private  final IEquipementRepository iEquipementRepository;
    private  final IReservationRepository iReservationRepository;
    private final VehiculeMapper vehiculeMapper;


    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Long id ,Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iVehiculeRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    @Transactional(readOnly = true) //opration de mahma ysir ma tmeslich base
    public List<Vehicule> findAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    @Transactional
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence= iAgenceRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("agence not found"));
        //affectation
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getById(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getById(idVehicule);
        Agence agence= iAgenceRepository.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("agence not found"));
        //Déaffectation
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }
    @Override
    public Vehicule assignToReservation(Long idVehicule, Long idReservation) {
        Vehicule vehicule = getById(idVehicule);
        Reservation reservation = iReservationRepository.findById(idReservation).orElseThrow(()-> new EntityNotFoundException("Reservation not found"));
        vehicule.getReservations().add(reservation);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToReservation(Long idVehicule, Long idReservation) {
        Vehicule vehicule = getById(idVehicule);
        Reservation reservation = iReservationRepository.findById(idReservation).orElseThrow(()-> new EntityNotFoundException("Reservation not found"));
        //Déaffectation
        vehicule.setReservations(null);
        return iVehiculeRepository.save(vehicule);
    }@Override
    public VehiculeDTO getVehiculeID(Long id) {
        Vehicule vehicule = iVehiculeRepository.findById(id).orElseThrow(null);
        return vehiculeMapper.toDto(vehicule);
    }@Override
    public VehiculeDTO addVehicule(VehiculeDTO dto) {
        Agence agence = iAgenceRepository.findByNom(dto.getNomAgence()).orElseThrow(()-> new EntityNotFoundException("Agence not found"));
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }@Override
    public List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie){
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie , min , max) ;
    }

    @Override
    public List<Vehicule> ListesVehiculesReserves(String Email) {
        return iVehiculeRepository.afficherVehiculeReserves(Email);
    }

    @Override
    //@Scheduled(fixedRate = 60000) //methode planifier 1min = 60000
    //8h30 de matin chaque SUN
    @Scheduled(cron = "0 30 8 * * SUN ")
    public void alert() {
        log.info("alert planifiée");
    }


}