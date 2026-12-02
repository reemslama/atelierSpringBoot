
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmploye;

import java.util.List;

@Tag(name = "EmployeRim", description = "Gestion : Employe")
@RestController
@RequestMapping("/Employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmploye iEmploye;

    // 1. Ajouter une Employe
    @Operation(summary = "Ajouter une Employe")
    @PostMapping("/add")
    public Employe createEmploye(@RequestBody Employe Employe) {
        return iEmploye.addEmploye(Employe);
    }

    // 2. Afficher une Employe par ID
    @Operation(summary = "Afficher une Employe par ID")
    @GetMapping("/{idEmploye}")
    public Employe afficherEmploye(
            @PathVariable("idEmploye") Long idEmploye) {

        return iEmploye.getById(idEmploye);
    }

    // 3. Modifier une Employe
    @Operation(summary = "Modifier une Employe")
    @PutMapping("/update/{idEmploye}")
    public Employe modifierEmploye(
            @PathVariable("idEmploye") Long idEmploye,
            @RequestBody Employe Employe) {

        return iEmploye.updateEmploye(idEmploye, Employe);
    }

    // 4. Supprimer une Employe
    @Operation(summary = "Supprimer une Employe")
    @DeleteMapping("/{idEmploye}")
    public void supprimerEmploye(
            @PathVariable("idEmploye") Long idEmploye) {

        iEmploye.deleteEmploye(idEmploye);
    }

    // 5. Afficher toutes les Employes
    @Operation(summary = "Afficher toutes les Employes")
    @GetMapping("/getAll")
    public List<Employe> afficherEmployes() {
        return iEmploye.findAll();
    }
}
