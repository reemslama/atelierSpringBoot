package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.service.IEmploye;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EmployeServices implements IEmploye {
    private final IEmployeRepository iEmployeRepository;// bel final
    @Override
    public Employe addEmploye(Employe Employe) {
        return iEmployeRepository.save(Employe);
    }

    @Override
    public Employe updateEmploye(Long id ,Employe Employe) {
        return iEmployeRepository.save(Employe);
    }

    @Override
    public void deleteEmploye(Long id) {
        iEmployeRepository.deleteById(id);
    }

    @Override
    public Employe getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iEmployeRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Employe not found"));
    }

    @Override
    public List<Employe> findAll() {
        return iEmployeRepository.findAll();
    }
}
