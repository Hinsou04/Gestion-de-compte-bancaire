package com.Labo.Gestion.de.compte.bancaire.repository;

import com.Labo.Gestion.de.compte.bancaire.model.TransactionBancaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionBancaire, Long> {
}
