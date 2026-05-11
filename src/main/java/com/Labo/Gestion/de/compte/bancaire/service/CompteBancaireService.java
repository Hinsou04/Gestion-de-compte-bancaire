package com.Labo.Gestion.de.compte.bancaire.service;

import com.Labo.Gestion.de.compte.bancaire.model.CompteBancaire;
import com.Labo.Gestion.de.compte.bancaire.repository.CompteBancaireRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompteBancaireService {
    private final CompteBancaireRepository compteBancaireRepository;

    public CompteBancaireService(CompteBancaireRepository compteBancaireRepository) {
        this.compteBancaireRepository = compteBancaireRepository;
    }

    // Ajouter un compte
    public CompteBancaire ajouterCompte(CompteBancaire compteBancaire){
        return compteBancaireRepository.save(compteBancaire);
    }
    // Afficher tous les compte
    public List<CompteBancaire> afficherTous(){
        return compteBancaireRepository.findAll();
    }
    // Rechercher un compte par id
    public CompteBancaire rechercherParId(Long id){
        return compteBancaireRepository.findById(id).orElseThrow(()->new RuntimeException("Compte introuvable"));
    }
    // Supprimer un compte
    public void supprimer(Long id){
        compteBancaireRepository.deleteById(id);
    }
}
