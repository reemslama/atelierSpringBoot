package tn.esprit.autoloc.service;

import tn.esprit.autoloc.DTO.VehiculeDTO;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehicule {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Long id ,Vehicule vehicule);
    void deleteVehicule(Long id);
    Vehicule getById(Long id);
    List<Vehicule> findAll();
    Vehicule assignToAgence(Long idVehicule , Long idAgence);
    Vehicule assignToEquipement(Long idVehicule , Long idEquipement);
    Vehicule UnassignToEquipements(Long idVehicule , Long idEquipement);
    Vehicule UnassignToAgence(Long idVehicule , Long idAgence);
    Vehicule assignToReservation(Long idVehicule , Long idReservation);
    Vehicule UnassignToReservation(Long idVehicule , Long idReservation);
    VehiculeDTO getVehiculeID(Long id);
    VehiculeDTO addVehicule(VehiculeDTO dto);
    List<Vehicule> getVehiculeParCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie , BigDecimal min , BigDecimal max);
    List<Vehicule> ListesVehiculesReserves(String Email);
    //une methoode qui est planifiee pas de type input/output donc void
    void  alert();

}