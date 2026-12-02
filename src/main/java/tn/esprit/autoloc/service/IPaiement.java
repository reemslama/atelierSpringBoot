package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

public interface IPaiement {
    Paiement addPaiement(Paiement Paiement);
    Paiement updatePaiement(Long id ,Paiement Paiement);
    void deletePaiement(Long id);
    Paiement getById(Long id);
    List<Paiement> findAll();
}
