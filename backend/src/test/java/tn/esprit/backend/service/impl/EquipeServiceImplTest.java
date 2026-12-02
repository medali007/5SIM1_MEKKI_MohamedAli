package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    private EquipeServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository);
    }

    @Test
    void shouldCoverCrudAndAssignments() {
        Entreprise entreprise = Entreprise.builder().id(2L).nom("ESPRIT").build();
        Projet projet = Projet.builder().id(3L).sujet("DevOps").build();
        Equipe equipe = Equipe.builder().id(1L).nom("Team A").projets(new ArrayList<>(List.of())).build();

        when(equipeRepository.save(equipe)).thenReturn(equipe);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));

        assertEquals(equipe, service.addEquipe(equipe));
        assertEquals(equipe, service.updateEquipe(equipe));
        assertEquals(equipe, service.getEquipeById(1L));
        assertEquals(List.of(equipe), service.getAllEquipes());
        assertEquals(List.of(equipe), service.getEquipesByEntreprise(2L));
        assertEquals(equipe, service.assignEquipeToEntreprise(1L, 2L));
        assertEquals(equipe, service.assignEquipeToProjet(1L, 3L));
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }
}
