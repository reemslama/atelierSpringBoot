
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenance;

import java.util.List;

@Tag(name = "MaintenanceRim", description = "Gestion : Maintenance")
@RestController
@RequestMapping("/Maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenance iMaintenance;

    // 1. Ajouter une Maintenance
    @Operation(summary = "Ajouter une Maintenance")
    @PostMapping("/add")
    public Maintenance createMaintenance(@RequestBody Maintenance Maintenance) {
        return iMaintenance.addMaintenance(Maintenance);
    }

    // 2. Afficher une Maintenance par ID
    @Operation(summary = "Afficher une Maintenance par ID")
    @GetMapping("/{idMaintenance}")
    public Maintenance afficherMaintenance(
            @PathVariable("idMaintenance") Long idMaintenance) {

        return iMaintenance.getById(idMaintenance);
    }

    // 3. Modifier une Maintenance
    @Operation(summary = "Modifier une Maintenance")
    @PutMapping("/update/{idMaintenance}")
    public Maintenance modifierMaintenance(
            @PathVariable("idMaintenance") Long idMaintenance,
            @RequestBody Maintenance Maintenance) {

        return iMaintenance.updateMaintenance(idMaintenance, Maintenance);
    }

    // 4. Supprimer une Maintenance
    @Operation(summary = "Supprimer une Maintenance")
    @DeleteMapping("/{idMaintenance}")
    public void supprimerMaintenance(
            @PathVariable("idMaintenance") Long idMaintenance) {

        iMaintenance.deleteMaintenance(idMaintenance);
    }

    // 5. Afficher toutes les Maintenances
    @Operation(summary = "Afficher toutes les Maintenances")
    @GetMapping("/getAll")
    public List<Maintenance> afficherMaintenances() {
        return iMaintenance.findAll();
    }
}
