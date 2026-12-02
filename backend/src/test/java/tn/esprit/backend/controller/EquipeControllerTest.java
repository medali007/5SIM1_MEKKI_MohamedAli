package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService service;

    private EquipeController controller;

    @BeforeEach
    void setUp() {
        controller = new EquipeController(service);
    }

    @Test
    void shouldCoverEquipeEndpoints() {
        Entreprise entreprise = Entreprise.builder().id(2L).nom("ESPRIT").adresse("Tunis").build();
        Equipe equipe = Equipe.builder().id(1L).nom("Team A").specialite("DevOps").entreprise(entreprise).build();
        EquipeDTO dto = new EquipeDTO(1L, "Team A", "DevOps",
                new EntrepriseDTO(2L, "ESPRIT", "Tunis"));

        when(service.addEquipe(any(Equipe.class))).thenReturn(equipe);
        when(service.updateEquipe(any(Equipe.class))).thenReturn(equipe);
        when(service.getEquipeById(1L)).thenReturn(equipe);
        when(service.getAllEquipes()).thenReturn(List.of(equipe));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(equipe));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(equipe);

        assertEquals("Team A", controller.addEquipe(dto).getNom());
        assertEquals("Team A", controller.updateEquipe(dto).getNom());
        assertEquals("Team A", controller.getEquipeById(1L).getNom());
        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(1, controller.getEquipesByEntreprise(2L).size());
        assertEquals("Team A", controller.assignEquipeToEntreprise(1L, 2L).getNom());
        assertEquals("Team A", controller.assignEquipeToProjet(1L, 3L).getNom());
        controller.deleteEquipe(1L);

        verify(service).deleteEquipe(1L);
        assertNull(controller.addEquipe(null));
    }
}
