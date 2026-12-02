package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.service.IContrat;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ContratServices implements IContrat {
    private final IContratRepository iContratRepository;// bel final
    @Override
    public Contrat addContrat(Contrat Contrat) {
        return iContratRepository.save(Contrat);
    }

    @Override
    public Contrat updateContrat(Long id ,Contrat Contrat) {
        return iContratRepository.save(Contrat);
    }

    @Override
    public void deleteContrat(Long id) {
        iContratRepository.deleteById(id);
    }

    @Override
    public Contrat getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iContratRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Contrat not found"));
    }

    @Override
    public List<Contrat> findAll() {
        return iContratRepository.findAll();
    }
}
