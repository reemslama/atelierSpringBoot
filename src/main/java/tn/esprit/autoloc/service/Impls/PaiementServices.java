package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;
import tn.esprit.autoloc.repository.IPaiementRepository;
import tn.esprit.autoloc.service.IPaiement;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PaiementServices implements IPaiement {
    private final IPaiementRepository iPaiementRepository;// bel final
    @Override
    public Paiement addPaiement(Paiement Paiement) {
        return iPaiementRepository.save(Paiement);
    }

    @Override
    public Paiement updatePaiement(Long id ,Paiement Paiement) {
        return iPaiementRepository.save(Paiement);
    }

    @Override
    public void deletePaiement(Long id) {
        iPaiementRepository.deleteById(id);
    }

    @Override
    public Paiement getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iPaiementRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Paiement not found"));
    }

    @Override
    public List<Paiement> findAll() {
        return iPaiementRepository.findAll();
    }
}
