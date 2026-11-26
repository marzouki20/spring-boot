package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record VehiculeDto(
        Long idVehicule,
        @NotBlank String immatriculation,
        @NotBlank String marque,
        @NotBlank String modele,
        @NotNull CategorieVehicule categorie,
        @NotNull @PositiveOrZero BigDecimal tarifJournalier,
        @NotNull StatutVehicule statut,
        Long idAgence,
        List<Long> idEquipements) {
}
