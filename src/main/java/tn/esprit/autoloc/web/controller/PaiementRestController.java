
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiement;

import java.util.List;

@Tag(name = "PaiementRim", description = "Gestion : Paiement")
@RestController
@RequestMapping("/Paiements")
@RequiredArgsConstructor
public class PaiementRestController {

    private final IPaiement iPaiement;

    // 1. Ajouter une Paiement
    @Operation(summary = "Ajouter une Paiement")
    @PostMapping("/add")
    public Paiement createPaiement(@RequestBody Paiement Paiement) {
        return iPaiement.addPaiement(Paiement);
    }

    // 2. Afficher une Paiement par ID
    @Operation(summary = "Afficher une Paiement par ID")
    @GetMapping("/{idPaiement}")
    public Paiement afficherPaiement(
            @PathVariable("idPaiement") Long idPaiement) {

        return iPaiement.getById(idPaiement);
    }

    // 3. Modifier une Paiement
    @Operation(summary = "Modifier une Paiement")
    @PutMapping("/update/{idPaiement}")
    public Paiement modifierPaiement(
            @PathVariable("idPaiement") Long idPaiement,
            @RequestBody Paiement Paiement) {

        return iPaiement.updatePaiement(idPaiement, Paiement);
    }

    // 4. Supprimer une Paiement
    @Operation(summary = "Supprimer une Paiement")
    @DeleteMapping("/{idPaiement}")
    public void supprimerPaiement(
            @PathVariable("idPaiement") Long idPaiement) {

        iPaiement.deletePaiement(idPaiement);
    }

    // 5. Afficher toutes les Paiements
    @Operation(summary = "Afficher toutes les Paiements")
    @GetMapping("/getAll")
    public List<Paiement> afficherPaiements() {
        return iPaiement.findAll();
    }
}
