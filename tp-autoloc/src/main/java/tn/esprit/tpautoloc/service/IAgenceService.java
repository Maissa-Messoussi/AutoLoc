package tn.esprit.tpautoloc.service;

import java.util.List;
import java.util.Optional;
import tn.esprit.tpautoloc.web.dto.AgenceDTO;

public interface IAgenceService {
    AgenceDTO creer(AgenceDTO dto);
    AgenceDTO findById(Long id);
    List<AgenceDTO> findAll();
    AgenceDTO update(Long id, AgenceDTO dto);
    void deleteById(Long id);
    Optional<AgenceDTO> findByVille(String ville);

    // TEMPORAIRE (Atelier 10) : à supprimer après les tests
    void testerExceptionAOP();
}