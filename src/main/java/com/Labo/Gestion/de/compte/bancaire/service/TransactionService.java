package com.Labo.Gestion.de.compte.bancaire.service;

import com.Labo.Gestion.de.compte.bancaire.enums.StatutTransaction;
import com.Labo.Gestion.de.compte.bancaire.enums.TypeTransaction;
import com.Labo.Gestion.de.compte.bancaire.model.CompteBancaire;
import com.Labo.Gestion.de.compte.bancaire.model.TransactionBancaire;
import com.Labo.Gestion.de.compte.bancaire.repository.CompteBancaireRepository;
import com.Labo.Gestion.de.compte.bancaire.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CompteBancaireRepository compteBancaireRepository;

    public TransactionService(TransactionRepository transactionRepository, CompteBancaireRepository compteBancaireRepository) {
        this.transactionRepository = transactionRepository;
        this.compteBancaireRepository = compteBancaireRepository;
    }

    @Transactional
    public TransactionBancaire effectuerTransaction(
            TransactionBancaire transactionBancaire) {
        // Compte source

        // verifie si compte bancaire existe
        if (transactionBancaire.getCompteBancaire()==null){
            throw new RuntimeException("Compte bancaire oblicatoire");
        }
        // Verifie si id existe
        if (transactionBancaire.getCompteBancaire().getId() == null){
            throw new RuntimeException("Id du compte obligatoire");
        }

        // Recherche compte source
        CompteBancaire compteSource =
                compteBancaireRepository.findById(
                                transactionBancaire.getCompteBancaire().getId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Compte introuvable"));
        Double montant = transactionBancaire.getMontant();
        // DEPOT
        if(transactionBancaire.getTypeTransaction()
                == TypeTransaction.DEPOT){
            compteSource.setSolde(
                    compteSource.getSolde() + montant);
            transactionBancaire.setSatutTransaction(
                    StatutTransaction.SUCCES);
            transactionBancaire.setMessageErreur("");
        }
        // RETRAIT
        else if(transactionBancaire.getTypeTransaction()
                == TypeTransaction.RETRAIT){
            // vérifier solde
            if(compteSource.getSolde() < montant){
                transactionBancaire.setSatutTransaction(
                        StatutTransaction.ECHEC);
                transactionBancaire.setMessageErreur(
                        "Solde insuffisant");
                return transactionRepository
                        .save(transactionBancaire);
            }
            // diminuer solde
            compteSource.setSolde(
                    compteSource.getSolde() - montant);
            transactionBancaire.setSatutTransaction(
                    StatutTransaction.SUCCES);
            transactionBancaire.setMessageErreur("");
        }
        // TRANSFERT
        else if(transactionBancaire.getTypeTransaction()
                == TypeTransaction.TRANSFERT){
            // rechercher compte destinataire
            CompteBancaire compteDestination =
                    compteBancaireRepository.findByNumeroCompte(
                                    transactionBancaire.getCompteBancaire().getId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Compte destinataire introuvable"));
            // vérifier solde
            if(compteSource.getSolde( ) < montant){
                transactionBancaire.setSatutTransaction(
                        StatutTransaction.ECHEC);
                transactionBancaire.setMessageErreur(
                        "Solde insuffisant");
                return transactionRepository
                        .save(transactionBancaire);
            }
            // débit source
            compteSource.setSolde(
                    compteSource.getSolde() - montant);
            // crédit destination
            compteDestination.setSolde(
                    compteDestination.getSolde() + montant);
            // sauvegarder destination
            compteBancaireRepository.save(compteDestination);
            transactionBancaire.setSatutTransaction(
                    StatutTransaction.SUCCES);
            transactionBancaire.setMessageErreur("");
        }
        // sauvegarder source
        compteBancaireRepository.save(compteSource);
        // sauvegarder transaction
        return transactionRepository.save(transactionBancaire);
    }
    // afficher transactions
    public List<TransactionBancaire> afficherTransactions(){
        return transactionRepository.findAll();
    }
}
