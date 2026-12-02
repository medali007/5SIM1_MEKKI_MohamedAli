package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("Backend").build();
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail);
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(detail);
        when(service.getProjetDetailleById(1L)).thenReturn(detail);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(detail));
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(List.of(detail));
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detail);

        assertEquals(detail, controller.addProjetDetaille(detail));
        assertEquals(detail, controller.updateProjetDetaille(detail));
        assertEquals(detail, controller.getProjetDetailleById(1L));
        assertEquals(List.of(detail), controller.getAllProjetsDetailles());
        assertEquals(List.of(detail), controller.getProjetDetaillesByProjet(2L));
        assertEquals(detail, controller.assignProjetDetailleToProjet(1L, 2L));
        controller.deleteProjetDetaille(1L);

        verify(service).deleteProjetDetaille(1L);
    }
}
