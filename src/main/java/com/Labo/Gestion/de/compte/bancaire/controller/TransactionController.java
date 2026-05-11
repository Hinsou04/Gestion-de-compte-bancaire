package com.Labo.Gestion.de.compte.bancaire.controller;

import com.Labo.Gestion.de.compte.bancaire.model.TransactionBancaire;
import com.Labo.Gestion.de.compte.bancaire.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionBancaire effectuerTransaction(
            @RequestBody TransactionBancaire transaction){
        return transactionService
                .effectuerTransaction(transaction);
    }
    @GetMapping
    public List<TransactionBancaire> afficherTransactions(){
        return transactionService
                .afficherTransactions();
    }
}
