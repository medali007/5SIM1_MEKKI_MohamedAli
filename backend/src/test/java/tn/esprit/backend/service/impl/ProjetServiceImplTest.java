package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository repository;

    private ProjetServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ProjetServiceImpl(repository);
    }

    @Test
    void shouldAddUpdateGetAndDeleteProjet() {
        Projet projet = Projet.builder().id(1L).sujet("DevOps").build();
        when(repository.save(projet)).thenReturn(projet);
        when(repository.findById(1L)).thenReturn(Optional.of(projet));
        when(repository.findAll()).thenReturn(List.of(projet));

        assertEquals(projet, service.addProjet(projet));
        assertEquals(projet, service.updateProjet(projet));
        assertEquals(projet, service.getProjetById(1L));
        assertEquals(List.of(projet), service.getAllProjets());
        service.deleteProjet(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void shouldReturnNullWhenProjetDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }
}
