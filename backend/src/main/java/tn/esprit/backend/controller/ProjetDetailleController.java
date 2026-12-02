package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return toDTO(projetDetailleService.addProjetDetaille(toEntity(projetDetailleDTO)));
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return toDTO(projetDetailleService.updateProjetDetaille(toEntity(projetDetailleDTO)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return toDTO(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return toDTO(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }

    private ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        if (dto == null) {
            return null;
        }
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(dto.getId());
        detail.setDescription(dto.getDescription());
        detail.setTechnologie(dto.getTechnologie());
        detail.setCoutProvisoire(dto.getCoutProvisoire());
        detail.setDateDebut(dto.getDateDebut());
        if (dto.getProjet() != null) {
            Projet projet = new Projet();
            projet.setId(dto.getProjet().getId());
            projet.setSujet(dto.getProjet().getSujet());
            detail.setProjet(projet);
        }
        return detail;
    }

    private ProjetDetailleDTO toDTO(ProjetDetaille detail) {
        if (detail == null) {
            return null;
        }
        ProjetDTO projetDTO = null;
        if (detail.getProjet() != null) {
            projetDTO = new ProjetDTO(detail.getProjet().getId(), detail.getProjet().getSujet());
        }
        return new ProjetDetailleDTO(
                detail.getId(),
                detail.getDescription(),
                detail.getTechnologie(),
                detail.getCoutProvisoire(),
                detail.getDateDebut(),
                projetDTO
        );
    }
}
