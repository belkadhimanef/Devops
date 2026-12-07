package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public Entreprise addEntreprise(@RequestBody EntrepriseRequest request) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(request.getNom());
        entreprise.setAdresse(request.getAdresse());
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update/{id}")
    public Entreprise updateEntreprise(@PathVariable Long id, @RequestBody EntrepriseRequest request) {
        Entreprise entreprise = entrepriseService.getEntrepriseById(id);
        entreprise.setNom(request.getNom());
        entreprise.setAdresse(request.getAdresse());
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
