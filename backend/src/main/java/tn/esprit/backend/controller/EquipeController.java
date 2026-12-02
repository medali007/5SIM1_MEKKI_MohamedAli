package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        Equipe equipe = equipeService.addEquipe(toEntity(equipeDTO));
        return toDTO(equipe);
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO equipeDTO) {
        Equipe equipe = equipeService.updateEquipe(toEntity(equipeDTO));
        return toDTO(equipe);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return toDTO(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return toDTO(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return toDTO(equipeService.assignEquipeToProjet(equipeId, projetId));
    }

    private Equipe toEntity(EquipeDTO dto) {
        if (dto == null) {
            return null;
        }

        Equipe equipe = new Equipe();
        equipe.setId(dto.getId());
        equipe.setNom(dto.getNom());
        equipe.setSpecialite(dto.getSpecialite());

        if (dto.getEntreprise() != null && dto.getEntreprise().getId() != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(dto.getEntreprise().getId());
            entreprise.setNom(dto.getEntreprise().getNom());
            entreprise.setAdresse(dto.getEntreprise().getAdresse());
            equipe.setEntreprise(entreprise);
        }

        return equipe;
    }

    private EquipeDTO toDTO(Equipe equipe) {
        if (equipe == null) {
            return null;
        }

        EntrepriseDTO entrepriseDTO = null;
        if (equipe.getEntreprise() != null) {
            entrepriseDTO = new EntrepriseDTO(
                    equipe.getEntreprise().getId(),
                    equipe.getEntreprise().getNom(),
                    equipe.getEntreprise().getAdresse()
            );
        }

        return new EquipeDTO(
                equipe.getId(),
                equipe.getNom(),
                equipe.getSpecialite(),
                entrepriseDTO
        );
    }
}
