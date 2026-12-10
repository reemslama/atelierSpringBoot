
package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;

public record VehiculeRequestDTO(

        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(
                regexp = "^[0-9]{3}TU[0-9]{4}$",
                message = "Format attendu : 120TU1001"
        )
        String immatriculation,

        @NotBlank(message = "La marque est obligatoire")
        @Size(max = 30, message = "30 caractères maximum")
        String marque,

        @NotBlank(message = "Le modèle est obligatoire")
        @Size(max = 30, message = "30 caractères maximum")
        String modele,

        @NotNull(message = "La catégorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "Le tarif est obligatoire")
        @DecimalMin(
                value = "0.0",
                inclusive = false,
                message = "Le tarif doit être strictement positif"
        )
        BigDecimal tarifJournalier,

        @NotNull(message = "L'agence est obligatoire")
        @Positive(message = "L'identifiant de l'agence doit être positif")
        Long agenceId

) {}
