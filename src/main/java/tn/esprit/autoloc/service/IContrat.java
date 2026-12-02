package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

public interface IContrat {
    Contrat addContrat(Contrat Contrat);
    Contrat updateContrat(Long id ,Contrat Contrat);
    void deleteContrat(Long id);
    Contrat getById(Long id);
    List<Contrat> findAll();
}
