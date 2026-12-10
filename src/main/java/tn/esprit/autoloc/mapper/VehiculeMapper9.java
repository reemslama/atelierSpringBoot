package tn.esprit.autoloc.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Builder;

import tn.esprit.autoloc.DTO.VehiculeRequestDTO;
import tn.esprit.autoloc.DTO.VehiculeResponseDTO;
import tn.esprit.autoloc.DTO.VehiculeResumeDTO;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper9 {

    // Entité vers DTO détaillé
    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatricule")
    @Mapping(target = "nomAgence", source = "agence.nom")
    @Mapping(target = "libellesEquipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);

    // Entité vers DTO résumé
    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatricule")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    // Liste
    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    // DTO vers entité
    @BeanMapping(builder = @Builder(disableBuilder = true))
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "immatricule", source = "immatriculation")
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }
}