package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;

public record AssignAgenceRequest(
        @NotNull(message = "idVehicule is required") Long idVehicule,
        @NotNull(message = "idAgence is required") Long idAgence) {
}
