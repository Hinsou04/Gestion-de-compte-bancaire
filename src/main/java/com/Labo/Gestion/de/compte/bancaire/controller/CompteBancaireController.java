package com.Labo.Gestion.de.compte.bancaire.controller;

import com.Labo.Gestion.de.compte.bancaire.model.CompteBancaire;
import com.Labo.Gestion.de.compte.bancaire.service.CompteBancaireService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
public class CompteBancaireController {
    private final CompteBancaireService compteBancaireService;

    public CompteBancaireController(CompteBancaireService compteBancaireService) {
        this.compteBancaireService = compteBancaireService;
    }

    // Ajouter un compte
    @PostMapping
    public CompteBancaire ajouterCompteBenacaire(@RequestBody CompteBancaire compteBancaire){
        return compteBancaireService.ajouterCompte(compteBancaire);
    }
    // Afficher tous les comptes
    @GetMapping
    public List<CompteBancaire> afficherTous(){
        return compteBancaireService.afficherTous();
    }
    // Rechercher un compte par id
    @GetMapping("/{id}")
    public CompteBancaire rechercher(@PathVariable Long id){
        return compteBancaireService.rechercherParId(id);
    }
    // Supprimer un compte
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id){
        compteBancaireService.supprimer(id);
    }
}
