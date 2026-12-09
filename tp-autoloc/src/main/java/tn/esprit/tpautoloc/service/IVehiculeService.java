package tn.esprit.tpautoloc.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.tpautoloc.web.dto.VehiculeDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.esprit.tpautoloc.domain.enums.CategorieVehicule;
import tn.esprit.tpautoloc.domain.enums.StatutVehicule;

public interface IVehiculeService {
    VehiculeDTO creer(VehiculeDTO dto);
    VehiculeDTO findById(Long id);
    List<VehiculeDTO> findAll();
    VehiculeDTO update(Long id, VehiculeDTO dto);
    void deleteById(Long id);
    void affecterVehiculeAAgence(Long vehiculeId, Long agenceId);
    void desaffecterVehiculeDeAgence(Long vehiculeId);
    void affecterEquipementAVehicule(Long vehiculeId, Long equipementId);
    void desaffecterEquipementDeVehicule(Long vehiculeId, Long equipementId);
    List<VehiculeDTO> findByAgenceVille(String ville);
    Page<VehiculeDTO> findByStatut(StatutVehicule statut, Pageable pageable);
    List<VehiculeDTO> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                     LocalDate dateDebut, LocalDate dateFin);

    // TEMPORAIRE (Atelier 10) : à supprimer après les tests
    long testerPerformanceAOP();
}