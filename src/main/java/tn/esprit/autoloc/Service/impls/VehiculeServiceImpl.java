
package tn.esprit.autoloc.Service.impls;

import jakarta.persistence.EntityNotFoundException;
import tn.esprit.autoloc.Repository.IAgenceRepository;
import tn.esprit.autoloc.Repository.IEquipementRepository;
import tn.esprit.autoloc.Repository.IVehiculeRepository;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;

    public VehiculeServiceImpl(
            IVehiculeRepository iVehiculeRepository,
            IAgenceRepository iAgenceRepository,
            IEquipementRepository iEquipementRepository) {

        this.vehiculeRepository = iVehiculeRepository;
        this.iAgenceRepository = iAgenceRepository;
        this.iEquipementRepository = iEquipementRepository;
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Vehicle not found: " + id));
    }

    @Override
    public Vehicule getById(Long id) {
        return findById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal minTarif,
            BigDecimal maxTarif) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, minTarif, maxTarif);
    }

    @Override
    public Vehicule add(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {

        Vehicule existingVehicule = findById(id);

        existingVehicule.setImmatriculation(vehicule.getImmatriculation());
        existingVehicule.setMarque(vehicule.getMarque());
        existingVehicule.setModele(vehicule.getModele());
        existingVehicule.setCategorie(vehicule.getCategorie());
        existingVehicule.setTarifJournalier(vehicule.getTarifJournalier());
        existingVehicule.setStatut(vehicule.getStatut());
        existingVehicule.setAgence(vehicule.getAgence());
        existingVehicule.setEquipements(vehicule.getEquipements());

        return vehiculeRepository.save(existingVehicule);
    }

    @Override
    public void delete(Long id) {
        Vehicule vehicule = findById(id);
        vehiculeRepository.delete(vehicule);
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {

        Vehicule vehicule = findById(idVehicule);

        agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new EntityNotFoundException("Agence not found: " + idAgence));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // Assign multiple equipements to a vehicle
    @Override
    public Vehicule assignEquipements(Long idVehicule, List<Long> idEquipements) {

        Vehicule vehicule = findById(idVehicule);

        for (Long idEquipement : idEquipements) {

            Equipement equipement = iEquipementRepository.findById(idEquipement)
                    .orElseThrow(() ->
                            new EntityNotFoundException(
                                    "Equipement not found: " + idEquipement));

            if (!vehicule.getEquipements().contains(equipement)) {
                vehicule.getEquipements().add(equipement);
            }
        }

        return vehiculeRepository.save(vehicule);
    }

    // Unassign one equipement from a vehicle
    public Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = findById(idVehicule);

        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() ->
                        new EntityNotFoundException("Equipement not found: "));
4
        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }
}
