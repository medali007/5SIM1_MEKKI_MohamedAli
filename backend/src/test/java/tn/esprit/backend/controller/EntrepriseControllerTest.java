package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService service;

    private EntrepriseController controller;

    @BeforeEach
    void setUp() {
        controller = new EntrepriseController(service);
    }

    @Test
    void shouldCoverEntrepriseEndpoints() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();
        EntrepriseDTO dto = new EntrepriseDTO(1L, "ESPRIT", "Tunis");

        when(service.addEntreprise(any(Entreprise.class))).thenReturn(entreprise);
        when(service.updateEntreprise(any(Entreprise.class))).thenReturn(entreprise);
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);
        when(service.getAllEntreprises()).thenReturn(List.of(entreprise));

        assertEquals(dto.getNom(), controller.addEntreprise(dto).getNom());
        assertEquals(dto.getNom(), controller.updateEntreprise(dto).getNom());
        assertEquals(dto.getNom(), controller.getEntrepriseById(1L).getNom());
        assertEquals(1, controller.getAllEntreprises().size());
        controller.deleteEntreprise(1L);

        verify(service).deleteEntreprise(1L);
        assertNull(controller.addEntreprise(null));
    }
}
