package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO projetDTO) {
        return toDTO(projetService.addProjet(toEntity(projetDTO)));
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO projetDTO) {
        return toDTO(projetService.updateProjet(toEntity(projetDTO)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return toDTO(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return projetService.getAllProjets()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private Projet toEntity(ProjetDTO dto) {
        if (dto == null) {
            return null;
        }
        Projet projet = new Projet();
        projet.setId(dto.getId());
        projet.setSujet(dto.getSujet());
        return projet;
    }

    private ProjetDTO toDTO(Projet projet) {
        if (projet == null) {
            return null;
        }
        return new ProjetDTO(projet.getId(), projet.getSujet());
    }
}
