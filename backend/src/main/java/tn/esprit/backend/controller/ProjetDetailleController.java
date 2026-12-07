package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setDescription(request.getDescription());
        projetDetaille.setTechnologie(request.getTechnologie());
        projetDetaille.setCoutProvisoire(request.getCoutProvisoire());
        projetDetaille.setDateDebut(request.getDateDebut());
        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update/{id}")
    public ProjetDetaille updateProjetDetaille(@PathVariable Long id, @RequestBody ProjetDetailleRequest request) {
        ProjetDetaille projetDetaille = projetDetailleService.getProjetDetailleById(id);
        projetDetaille.setDescription(request.getDescription());
        projetDetaille.setTechnologie(request.getTechnologie());
        projetDetaille.setCoutProvisoire(request.getCoutProvisoire());
        projetDetaille.setDateDebut(request.getDateDebut());
        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
