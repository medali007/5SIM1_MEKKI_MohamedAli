package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository repository;

    @Mock
    private ProjetRepository projetRepository;

    private ProjetDetailleServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ProjetDetailleServiceImpl(repository, projetRepository);
    }

    @Test
    void shouldCoverCrudAndAssignmentMethods() {
        Projet projet = Projet.builder().id(2L).sujet("DevOps").build();
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("Backend").projet(projet).build();

        when(repository.save(detail)).thenReturn(detail);
        when(repository.findById(1L)).thenReturn(Optional.of(detail));
        when(repository.findAll()).thenReturn(List.of(detail));
        when(repository.findByProjetId(2L)).thenReturn(List.of(detail));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));

        assertEquals(detail, service.addProjetDetaille(detail));
        assertEquals(detail, service.updateProjetDetaille(detail));
        assertEquals(detail, service.getProjetDetaillesByProjet(2L).get(0));
        assertEquals(detail, service.getProjetDetailleById(1L));
        assertEquals(List.of(detail), service.getAllProjetsDetailles());
        assertEquals(detail, service.assignProjetDetailleToProjet(1L, 2L));
        service.deleteProjetDetaille(1L);

        verify(repository).deleteById(1L);
    }
}
