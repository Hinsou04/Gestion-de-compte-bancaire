package com.Labo.Gestion.de.compte.bancaire.repository;

import com.Labo.Gestion.de.compte.bancaire.model.CompteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompteBancaireRepository extends JpaRepository<CompteBancaire, Long> {


    Optional<CompteBancaire> findByNumeroCompte(Long numeroCompte);
}
