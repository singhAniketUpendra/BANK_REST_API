package com.aniket.Bank_System_API.Service.impl;

import com.aniket.Bank_System_API.Entity.Transaction;
import com.aniket.Bank_System_API.Repositry.TransactionRepo;
import com.aniket.Bank_System_API.Service.TransactionServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService implements TransactionServiceInterface {

    @Autowired
    TransactionRepo tranRepo;

    @Override
    public List<Transaction> getFilteredTransactions(Long amount1, Long amount2, LocalDate date1, LocalDate date2, String type) {
        return tranRepo.findFilteredTransactions(amount1, amount2, date1, date2, type);
    }




    @Override
    public List<Transaction> getAllTransaction() {
        return tranRepo.findAll();
    }

//    @Override
//    public List<Transaction> getAllAbove(long amount) {
//        return tranRepo.getAllAbove(amount);
//    }
//
//    @Override
//    public List<Transaction> getAllBelow(long amount) {
//        return tranRepo.getAllBelow(amount);
//    }
//
//    @Override
//    public List<Transaction> getAllBetween(long amount1, long amount2) {
//        return tranRepo.getAllBetween(amount1,amount2);
//    }
//
//    @Override
//    public List<Transaction> getTransactionBetweenDate(LocalDate from, LocalDate to) {
//        return tranRepo.getTransactionBetweenDate(from, to);
//    }
}
