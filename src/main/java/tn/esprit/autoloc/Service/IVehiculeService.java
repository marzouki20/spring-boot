package tn.esprit.autoloc.Service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule findById(Long id);

    Vehicule getById(Long id);

    List<Vehicule> getAll();

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal minTarif,
            BigDecimal maxTarif);

    Vehicule add(Vehicule vehicule);

    Vehicule update(Long id, Vehicule vehicule);

    void delete(Long id);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);



    Vehicule assignEquipements(Long idVehicule, List<Long> idEquipements);
    Vehicule unassignFromEquipement(Long idVehicule, Long idEquipement);
}
