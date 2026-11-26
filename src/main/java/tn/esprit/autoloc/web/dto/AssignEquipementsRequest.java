package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AssignEquipementsRequest(
        @NotNull(message = "idVehicule is required") Long idVehicule,
        @NotEmpty(message = "idEquipements is required") List<@NotNull Long> idEquipements) {
}
