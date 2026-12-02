package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
        when(service.addProjet(any(Projet.class))).thenReturn(projet);
        when(service.updateProjet(any(Projet.class))).thenReturn(projet);
        when(service.getProjetById(1L)).thenReturn(projet);
        when(service.getAllProjets()).thenReturn(List.of(projet));

        assertEquals(projet, controller.addProjet(projet));
        assertEquals(projet, controller.updateProjet(projet));
        assertEquals(projet, controller.getProjetById(1L));
        assertEquals(List.of(projet), controller.getAllProjets());
        controller.deleteProjet(1L);

        verify(service).deleteProjet(1L);
    }
}
