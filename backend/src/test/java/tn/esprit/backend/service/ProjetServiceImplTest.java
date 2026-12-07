package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = Projet.builder()
                .id(1L)
                .sujet("Développement Web DevOps")
                .build();
    }

    @Test
    void addProjet_shouldSaveAndReturnProjet() {
        when(projetRepository.save(any(Projet.class))).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertThat(result).isNotNull();
        assertThat(result.getSujet()).isEqualTo("Développement Web DevOps");
        verify(projetRepository, times(1)).save(projet);
    }

    @Test
    void updateProjet_shouldSaveAndReturnUpdatedProjet() {
        Projet updated = Projet.builder().id(1L).sujet("Projet Mis à Jour").build();
        when(projetRepository.save(any(Projet.class))).thenReturn(updated);

        Projet result = projetService.updateProjet(updated);

        assertThat(result.getSujet()).isEqualTo("Projet Mis à Jour");
        verify(projetRepository, times(1)).save(updated);
    }

    @Test
    void deleteProjet_shouldCallDeleteById() {
        doNothing().when(projetRepository).deleteById(1L);

        projetService.deleteProjet(1L);

        verify(projetRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetById_whenFound_shouldReturnProjet() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getSujet()).isEqualTo("Développement Web DevOps");
    }

    @Test
    void getProjetById_whenNotFound_shouldReturnNull() {
        when(projetRepository.findById(42L)).thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(42L);

        assertThat(result).isNull();
    }

    @Test
    void getAllProjets_shouldReturnAllProjets() {
        Projet second = Projet.builder().id(2L).sujet("Projet IA").build();
        when(projetRepository.findAll()).thenReturn(Arrays.asList(projet, second));

        List<Projet> results = projetService.getAllProjets();

        assertThat(results).hasSize(2);
        assertThat(results).extracting(Projet::getSujet)
                .containsExactly("Développement Web DevOps", "Projet IA");
    }
}
