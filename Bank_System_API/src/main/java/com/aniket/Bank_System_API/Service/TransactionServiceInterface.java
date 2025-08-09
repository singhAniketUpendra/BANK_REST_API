package com.aniket.Bank_System_API.Service;

import com.aniket.Bank_System_API.Entity.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface TransactionServiceInterface {
//    public List<Transaction> getAllTransaction();
//    public List<Transaction> getAllAbove(long amount);
//    public List<Transaction> getAllBelow(long amount);
//    public List<Transaction> getAllBetween(long amount1 , long amount2);
//    public List<Transaction> getTransactionBetweenDate(LocalDate from, LocalDate to);

    public List<Transaction> getFilteredTransactions(Long amount1, Long amount2, LocalDate date1, LocalDate date2, String type);
    public List<Transaction> getAllTransaction();
}
