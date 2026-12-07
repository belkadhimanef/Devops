package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe;
    private Entreprise entreprise;
    private Projet projet;

    @BeforeEach
    void setUp() {
        entreprise = Entreprise.builder().id(1L).nom("ESPRIT Tech").adresse("Tunis").build();
        projet = Projet.builder().id(1L).sujet("Projet DevOps").build();
        equipe = Equipe.builder()
                .id(1L)
                .nom("Team Alpha")
                .specialite("Backend")
                .projets(new ArrayList<>())
                .build();
    }

    @Test
    void addEquipe_shouldSaveAndReturnEquipe() {
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        Equipe result = equipeService.addEquipe(equipe);

        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("Team Alpha");
        assertThat(result.getSpecialite()).isEqualTo("Backend");
        verify(equipeRepository, times(1)).save(equipe);
    }

    @Test
    void updateEquipe_shouldSaveAndReturnUpdatedEquipe() {
        Equipe updated = Equipe.builder().id(1L).nom("Team Beta").specialite("Frontend").build();
        when(equipeRepository.save(any(Equipe.class))).thenReturn(updated);

        Equipe result = equipeService.updateEquipe(updated);

        assertThat(result.getNom()).isEqualTo("Team Beta");
        verify(equipeRepository, times(1)).save(updated);
    }

    @Test
    void deleteEquipe_shouldCallDeleteById() {
        doNothing().when(equipeRepository).deleteById(1L);

        equipeService.deleteEquipe(1L);

        verify(equipeRepository, times(1)).deleteById(1L);
    }

    @Test
    void getEquipeById_whenFound_shouldReturnEquipe() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        Equipe result = equipeService.getEquipeById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void getEquipeById_whenNotFound_shouldReturnNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        Equipe result = equipeService.getEquipeById(99L);

        assertThat(result).isNull();
    }

    @Test
    void getAllEquipes_shouldReturnAllEquipes() {
        Equipe second = Equipe.builder().id(2L).nom("Team Gamma").specialite("DevOps").build();
        when(equipeRepository.findAll()).thenReturn(Arrays.asList(equipe, second));

        List<Equipe> results = equipeService.getAllEquipes();

        assertThat(results).hasSize(2);
        assertThat(results).extracting(Equipe::getNom).containsExactly("Team Alpha", "Team Gamma");
    }

    @Test
    void getEquipesByEntreprise_shouldReturnEquipesForGivenEntreprise() {
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(List.of(equipe));

        List<Equipe> results = equipeService.getEquipesByEntreprise(1L);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getNom()).isEqualTo("Team Alpha");
    }

    @Test
    void assignEquipeToEntreprise_shouldSetEntrepriseAndSave() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        Equipe assigned = Equipe.builder().id(1L).nom("Team Alpha").specialite("Backend")
                .entreprise(entreprise).build();
        when(equipeRepository.save(any(Equipe.class))).thenReturn(assigned);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 1L);

        assertThat(result.getEntreprise()).isNotNull();
        assertThat(result.getEntreprise().getNom()).isEqualTo("ESPRIT Tech");
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_shouldAddProjetToEquipeAndSave() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 1L);

        assertThat(result.getProjets()).contains(projet);
        verify(equipeRepository).save(equipe);
    }
}
