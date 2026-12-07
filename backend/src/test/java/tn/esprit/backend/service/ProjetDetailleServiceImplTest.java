package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille projetDetaille;
    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = Projet.builder().id(1L).sujet("Projet DevOps").build();
        projetDetaille = ProjetDetaille.builder()
                .id(1L)
                .description("Développement d'une API REST")
                .technologie("Spring Boot")
                .coutProvisoire(5000.0)
                .dateDebut(LocalDate.of(2025, 1, 15))
                .build();
    }

    @Test
    void addProjetDetaille_shouldSaveAndReturnProjetDetaille() {
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenReturn(projetDetaille);

        ProjetDetaille result = projetDetailleService.addProjetDetaille(projetDetaille);

        assertThat(result).isNotNull();
        assertThat(result.getDescription()).isEqualTo("Développement d'une API REST");
        assertThat(result.getTechnologie()).isEqualTo("Spring Boot");
        assertThat(result.getCoutProvisoire()).isEqualTo(5000.0);
        verify(projetDetailleRepository, times(1)).save(projetDetaille);
    }

    @Test
    void updateProjetDetaille_shouldSaveAndReturnUpdatedProjetDetaille() {
        ProjetDetaille updated = ProjetDetaille.builder()
                .id(1L)
                .description("Description Mise à Jour")
                .technologie("Angular")
                .coutProvisoire(7500.0)
                .dateDebut(LocalDate.of(2025, 3, 1))
                .build();
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenReturn(updated);

        ProjetDetaille result = projetDetailleService.updateProjetDetaille(updated);

        assertThat(result.getTechnologie()).isEqualTo("Angular");
        assertThat(result.getCoutProvisoire()).isEqualTo(7500.0);
        verify(projetDetailleRepository, times(1)).save(updated);
    }

    @Test
    void deleteProjetDetaille_shouldCallDeleteById() {
        doNothing().when(projetDetailleRepository).deleteById(1L);

        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_whenFound_shouldReturnProjetDetaille() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));

        ProjetDetaille result = projetDetailleService.getProjetDetailleById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getDateDebut()).isEqualTo(LocalDate.of(2025, 1, 15));
    }

    @Test
    void getProjetDetailleById_whenNotFound_shouldReturnNull() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        ProjetDetaille result = projetDetailleService.getProjetDetailleById(99L);

        assertThat(result).isNull();
    }

    @Test
    void getAllProjetsDetailles_shouldReturnAllEntries() {
        ProjetDetaille second = ProjetDetaille.builder()
                .id(2L).description("UI Design").technologie("Angular").coutProvisoire(3000.0).build();
        when(projetDetailleRepository.findAll()).thenReturn(Arrays.asList(projetDetaille, second));

        List<ProjetDetaille> results = projetDetailleService.getAllProjetsDetailles();

        assertThat(results).hasSize(2);
        assertThat(results).extracting(ProjetDetaille::getTechnologie)
                .containsExactly("Spring Boot", "Angular");
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnDetailsForGivenProjet() {
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(List.of(projetDetaille));

        List<ProjetDetaille> results = projetDetailleService.getProjetDetaillesByProjet(1L);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getDescription()).isEqualTo("Développement d'une API REST");
    }

    @Test
    void assignProjetDetailleToProjet_shouldSetProjetAndSave() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        ProjetDetaille assigned = ProjetDetaille.builder()
                .id(1L).description("Développement d'une API REST").technologie("Spring Boot")
                .coutProvisoire(5000.0).projet(projet).build();
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenReturn(assigned);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 1L);

        assertThat(result.getProjet()).isNotNull();
        assertThat(result.getProjet().getSujet()).isEqualTo("Projet DevOps");
        verify(projetDetailleRepository).save(projetDetaille);
    }
}
