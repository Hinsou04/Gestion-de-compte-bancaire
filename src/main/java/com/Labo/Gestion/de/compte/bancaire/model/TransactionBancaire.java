package com.Labo.Gestion.de.compte.bancaire.model;

import com.Labo.Gestion.de.compte.bancaire.enums.StatutTransaction;
import com.Labo.Gestion.de.compte.bancaire.enums.TypeTransaction;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionBancaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private TypeTransaction typeTransaction;
    @Column(name = "montant")
    private Double montant;
    private String description;
    @Column(name = "compteDestinataire")
    private String compteDestinataire;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateTransaction;
    @PrePersist
    public void avantCreation(){
        this.dateTransaction = LocalDateTime.now();
    }
    @Enumerated(EnumType.STRING)
    @Column(name = "satutTransaction",length=50)
    private StatutTransaction statutTransaction;
    private String messageErreur;
    @ManyToOne
    @JoinColumn(name = "compte_id")
    private CompteBancaire compte;


//    private CompteBancaire compteBancaire;


    public Double getMontant() {
        return montant;
    }

    public TypeTransaction getTypeTransaction() {
        return typeTransaction;
    }

    public void setSatutTransaction(StatutTransaction statutTransaction) {
        this.statutTransaction = statutTransaction;
    }

    public void setMessageErreur(String s) {
        this.messageErreur =messageErreur;
    }

    public String  getMessageErreur(String soldeInsuffisant) {
        return messageErreur;
    }

    public CompteBancaire getCompteBancaire() {
        return compte;
    }

    public void setCompteBancaire(CompteBancaire compte) {
        this.compte = compte;
    }
}
