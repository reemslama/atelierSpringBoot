package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {
    @NotNull (message ="l'immatriculation est obligatoire")
    private String immatriculation;
    @NotBlank(message = "la marque doit etre non vide")
    private String marque;
    private String modele;
    @Positive(message = "le tarif doit etre positive")
    private BigDecimal tarif;
    private String nomAgence;
}