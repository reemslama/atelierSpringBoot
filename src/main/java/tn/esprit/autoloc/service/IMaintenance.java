package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

public interface IMaintenance {
    Maintenance addMaintenance(Maintenance Maintenance);
    Maintenance updateMaintenance(Long id ,Maintenance Maintenance);
    void deleteMaintenance(Long id);
    Maintenance getById(Long id);
    List<Maintenance> findAll();
}
