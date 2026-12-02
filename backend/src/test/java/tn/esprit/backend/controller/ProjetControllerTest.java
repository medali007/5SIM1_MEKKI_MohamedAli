package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService service;

    private ProjetController controller;

    @BeforeEach
    void setUp() {
        controller = new ProjetController(service);
    }

    @Test
    void shouldCoverProjetEndpoints() {
        Projet projet = Projet.builder().id(1L).sujet("DevOps").build();
        ProjetDTO dto = new ProjetDTO(1L, "DevOps");
        when(service.addProjet(any(Projet.class))).thenReturn(projet);
        when(service.updateProjet(any(Projet.class))).thenReturn(projet);
        when(service.getProjetById(1L)).thenReturn(projet);
        when(service.getAllProjets()).thenReturn(List.of(projet));

        assertEquals(dto.getSujet(), controller.addProjet(dto).getSujet());
        assertEquals(dto.getSujet(), controller.updateProjet(dto).getSujet());
        assertEquals(dto.getSujet(), controller.getProjetById(1L).getSujet());
        assertEquals(1, controller.getAllProjets().size());
        controller.deleteProjet(1L);

        verify(service).deleteProjet(1L);
    }
}
