package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.service.IMaintenance;

import java.util.List;
@Service
@RequiredArgsConstructor
public class MaintenanceServices implements IMaintenance {
    private final IMaintenanceRepository iMaintenanceRepository;// bel final
    @Override
    public Maintenance addMaintenance(Maintenance Maintenance) {
        return iMaintenanceRepository.save(Maintenance);
    }

    @Override
    public Maintenance updateMaintenance(Long id ,Maintenance Maintenance) {
        return iMaintenanceRepository.save(Maintenance);
    }

    @Override
    public void deleteMaintenance(Long id) {
        iMaintenanceRepository.deleteById(id);
    }

    @Override
    public Maintenance getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iMaintenanceRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Maintenance not found"));
    }

    @Override
    public List<Maintenance> findAll() {
        return iMaintenanceRepository.findAll();
    }
}
