package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = Entreprise.builder()
                .id(1L)
                .nom("ESPRIT Tech")
                .adresse("Tunis, Tunisie")
                .build();
    }

    @Test
    void addEntreprise_shouldSaveAndReturnEntreprise() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("ESPRIT Tech");
        assertThat(result.getAdresse()).isEqualTo("Tunis, Tunisie");
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void updateEntreprise_shouldSaveAndReturnUpdatedEntreprise() {
        Entreprise updated = Entreprise.builder()
                .id(1L)
                .nom("ESPRIT Tech Updated")
                .adresse("Sfax, Tunisie")
                .build();
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(updated);

        Entreprise result = entrepriseService.updateEntreprise(updated);

        assertThat(result.getNom()).isEqualTo("ESPRIT Tech Updated");
        verify(entrepriseRepository, times(1)).save(updated);
    }

    @Test
    void deleteEntreprise_shouldCallDeleteById() {
        doNothing().when(entrepriseRepository).deleteById(1L);

        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository, times(1)).deleteById(1L);
    }

    @Test
    void getEntrepriseById_whenFound_shouldReturnEntreprise() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void getEntrepriseById_whenNotFound_shouldReturnNull() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(99L);

        assertThat(result).isNull();
    }

    @Test
    void getAllEntreprises_shouldReturnAllEntreprises() {
        Entreprise second = Entreprise.builder().id(2L).nom("Acme Corp").adresse("Sousse").build();
        when(entrepriseRepository.findAll()).thenReturn(Arrays.asList(entreprise, second));

        List<Entreprise> results = entrepriseService.getAllEntreprises();

        assertThat(results).hasSize(2);
        assertThat(results).extracting(Entreprise::getNom).containsExactly("ESPRIT Tech", "Acme Corp");
    }
}
