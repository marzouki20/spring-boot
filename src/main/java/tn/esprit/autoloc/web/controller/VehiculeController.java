package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.AssignAgenceRequest;
import tn.esprit.autoloc.web.dto.AssignEquipementsRequest;

import java.util.List;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping("/add")
    public VehiculeDto add(@Valid @RequestBody VehiculeDto dto) {
        Vehicule saved = vehiculeService.add(toEntity(dto));
        return applyRelations(saved, dto);
    }

    @GetMapping
    public List<VehiculeDto> getAll() {
        return vehiculeService.getAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/categorie/{categorie}")
    public List<VehiculeDto> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie).stream().map(this::toDto).toList();
    }

    @GetMapping("/categorie/{categorie}/tarif/{minTarif}/{maxTarif}")
    public List<VehiculeDto> findByCategorieAndTarifJournalierBetween(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal minTarif,
            @PathVariable BigDecimal maxTarif) {
        return vehiculeService.findByCategorieAndTarifJournalierBetween(categorie, minTarif, maxTarif)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public VehiculeDto getById(@PathVariable Long id) {
        return toDto(vehiculeService.getById(id));
    }

    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id, @Valid @RequestBody VehiculeDto dto) {
        Vehicule current = vehiculeService.getById(id);
        Vehicule update = toEntity(dto);
        update.setAgence(current.getAgence());
        update.setEquipements(current.getEquipements());
        return applyRelations(vehiculeService.update(id, update), dto);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public VehiculeDto assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return toDto(vehiculeService.assignToAgence(idVehicule, idAgence));
    }

    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    public VehiculeDto assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return toDto(vehiculeService.assignEquipements(
                idVehicule,
                List.of(idEquipement)
        ));
    }
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDto unassignEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return toDto(vehiculeService.unassignFromEquipement(idVehicule, idEquipement));
    }

    @PutMapping("/{idVehicule}/equipements")
    public VehiculeDto assignEquipements(@PathVariable Long idVehicule, @RequestBody List<Long> idEquipements) {
        return toDto(vehiculeService.assignEquipements(idVehicule, idEquipements));
    }

    @PutMapping("/assign-agence")
    public VehiculeDto assignToAgenceFromBody(@Valid @RequestBody AssignAgenceRequest request) {
        return toDto(vehiculeService.assignToAgence(request.idVehicule(), request.idAgence()));
    }

    @PutMapping("/assign-equipements")
    public VehiculeDto assignEquipementsFromBody(@Valid @RequestBody AssignEquipementsRequest request) {
        return toDto(vehiculeService.assignEquipements(request.idVehicule(), request.idEquipements()));
    }

    @DeleteMapping("/{id}")
    @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }

    private VehiculeDto applyRelations(Vehicule vehicule, VehiculeDto dto) {
        if (dto.idAgence() != null) {
            vehicule = vehiculeService.assignToAgence(vehicule.getIdVehicule(), dto.idAgence());
        }
        if (dto.idEquipements() != null && !dto.idEquipements().isEmpty()) {
            vehicule = vehiculeService.assignEquipements(vehicule.getIdVehicule(), dto.idEquipements());
        }
        return toDto(vehicule);
    }

    private Vehicule toEntity(VehiculeDto dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModele(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setStatut(dto.statut());
        return vehicule;
    }

    private VehiculeDto toDto(Vehicule vehicule) {
        return new VehiculeDto(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getAgence() == null ? null : vehicule.getAgence().getIdagence(),
                vehicule.getEquipements() == null ? List.of() : vehicule.getEquipements().stream()
                        .map(equipement -> equipement.getIdEquipement()).toList());
    }
}
