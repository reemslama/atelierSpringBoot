package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

public interface IEmploye {
    Employe addEmploye(Employe Employe);
    Employe updateEmploye(Long id ,Employe Employe);
    void deleteEmploye(Long id);
    Employe getById(Long id);
    List<Employe> findAll();
}
