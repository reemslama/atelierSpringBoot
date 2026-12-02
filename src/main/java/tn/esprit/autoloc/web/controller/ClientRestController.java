
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClient;

import java.util.List;

@Tag(name = "ClientRim", description = "Gestion : Client")
@RestController
@RequestMapping("/Clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClient iClient;

    // 1. Ajouter une Client
    @Operation(summary = "Ajouter une Client")
    @PostMapping("/add")
    public Client createClient(@RequestBody Client Client) {
        return iClient.addClient(Client);
    }

    // 2. Afficher une Client par ID
    @Operation(summary = "Afficher une Client par ID")
    @GetMapping("/{idClient}")
    public Client afficherClient(
            @PathVariable("idClient") Long idClient) {

        return iClient.getById(idClient);
    }

    // 3. Modifier une Client
    @Operation(summary = "Modifier une Client")
    @PutMapping("/update/{idClient}")
    public Client modifierClient(
            @PathVariable("idClient") Long idClient,
            @RequestBody Client Client) {

        return iClient.updateClient(idClient, Client);
    }

    // 4. Supprimer une Client
    @Operation(summary = "Supprimer une Client")
    @DeleteMapping("/{idClient}")
    public void supprimerClient(
            @PathVariable("idClient") Long idClient) {

        iClient.deleteClient(idClient);
    }

    // 5. Afficher toutes les Clients
    @Operation(summary = "Afficher toutes les Clients")
    @GetMapping("/getAll")
    public List<Client> afficherClients() {
        return iClient.findAll();
    }
}
