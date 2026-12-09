package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDTO {

    @NotBlank(message = "l'immatriculation est obligatoire")
    private String immatriculation;

    @NotBlank(message = "la marque doit etre non vide")
    private String marque;

    private String modele;

    @NotNull(message = "le tarif est obligatoire")
    @Positive(message = "le tarif doit etre positive")
    private BigDecimal tarif;

    @NotBlank(message = "le nom de l'agence est obligatoire")
    private String nomAgence;
}