
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContrat;

import java.util.List;

@Tag(name = "ContratRim", description = "Gestion : Contrat")
@RestController
@RequestMapping("/Contrats")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContrat iContrat;

    // 1. Ajouter une Contrat
    @Operation(summary = "Ajouter une Contrat")
    @PostMapping("/add")
    public Contrat createContrat(@RequestBody Contrat Contrat) {
        return iContrat.addContrat(Contrat);
    }

    // 2. Afficher une Contrat par ID
    @Operation(summary = "Afficher une Contrat par ID")
    @GetMapping("/{idContrat}")
    public Contrat afficherContrat(
            @PathVariable("idContrat") Long idContrat) {

        return iContrat.getById(idContrat);
    }

    // 3. Modifier une Contrat
    @Operation(summary = "Modifier une Contrat")
    @PutMapping("/update/{idContrat}")
    public Contrat modifierContrat(
            @PathVariable("idContrat") Long idContrat,
            @RequestBody Contrat Contrat) {

        return iContrat.updateContrat(idContrat, Contrat);
    }

    // 4. Supprimer une Contrat
    @Operation(summary = "Supprimer une Contrat")
    @DeleteMapping("/{idContrat}")
    public void supprimerContrat(
            @PathVariable("idContrat") Long idContrat) {

        iContrat.deleteContrat(idContrat);
    }

    // 5. Afficher toutes les Contrats
    @Operation(summary = "Afficher toutes les Contrats")
    @GetMapping("/getAll")
    public List<Contrat> afficherContrats() {
        return iContrat.findAll();
    }
}
