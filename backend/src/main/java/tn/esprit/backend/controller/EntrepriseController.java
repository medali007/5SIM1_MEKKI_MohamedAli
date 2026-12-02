package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entrepriseService.addEntreprise(toEntity(entrepriseDTO));
        return toDTO(entreprise);
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entrepriseService.updateEntreprise(toEntity(entrepriseDTO));
        return toDTO(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return toDTO(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private Entreprise toEntity(EntrepriseDTO dto) {
        if (dto == null) {
            return null;
        }

        Entreprise entreprise = new Entreprise();
        entreprise.setId(dto.getId());
        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());
        return entreprise;
    }

    private EntrepriseDTO toDTO(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }

        return new EntrepriseDTO(
                entreprise.getId(),
                entreprise.getNom(),
                entreprise.getAdresse()
        );
    }
}
