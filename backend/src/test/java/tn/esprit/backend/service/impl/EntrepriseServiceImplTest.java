package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository repository;

    private EntrepriseServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new EntrepriseServiceImpl(repository);
    }

    @Test
    void shouldAddUpdateGetAndDeleteEntreprise() {
        Entreprise entreprise = Entreprise.builder().id(1L).nom("ESPRIT").build();
        when(repository.save(entreprise)).thenReturn(entreprise);
        when(repository.findById(1L)).thenReturn(Optional.of(entreprise));
        when(repository.findAll()).thenReturn(List.of(entreprise));

        assertEquals(entreprise, service.addEntreprise(entreprise));
        assertEquals(entreprise, service.updateEntreprise(entreprise));
        assertEquals(entreprise, service.getEntrepriseById(1L));
        assertEquals(List.of(entreprise), service.getAllEntreprises());
        service.deleteEntreprise(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldReturnNullWhenEntrepriseDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
    }
}
