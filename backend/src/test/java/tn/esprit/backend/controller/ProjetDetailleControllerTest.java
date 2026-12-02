package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService service;

    private ProjetDetailleController controller;

    @BeforeEach
    void setUp() {
        controller = new ProjetDetailleController(service);
    }

    @Test
    void shouldCoverProjetDetailleEndpoints() {
        Projet projet = Projet.builder().id(2L).sujet("DevOps").build();
        ProjetDetaille detail = ProjetDetaille.builder()
                .id(1L)
                .description("Backend")
                .technologie("Spring")
                .coutProvisoire(100.0)
                .projet(projet)
                .build();
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Backend", "Spring", 100.0, null,
                new ProjetDTO(2L, "DevOps"));
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail);
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail);
        when(service.getProjetDetailleById(1L)).thenReturn(detail);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(detail));
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(List.of(detail));
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detail);

        assertEquals("Backend", controller.addProjetDetaille(dto).getDescription());
        assertEquals("Backend", controller.updateProjetDetaille(dto).getDescription());
        assertEquals("Backend", controller.getProjetDetailleById(1L).getDescription());
        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(1, controller.getProjetDetaillesByProjet(2L).size());
        assertEquals("Backend", controller.assignProjetDetailleToProjet(1L, 2L).getDescription());
        controller.deleteProjetDetaille(1L);

        verify(service).deleteProjetDetaille(1L);
    }
}
