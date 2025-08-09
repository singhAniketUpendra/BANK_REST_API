package com.aniket.Bank_System_API.Controller;

import com.aniket.Bank_System_API.Entity.Transaction;
import com.aniket.Bank_System_API.Service.impl.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
public class TransactionController {

    @Autowired
    TransactionService tranService;

    @GetMapping("/transactions/filter")
    public List<Transaction> getFilteredTransactions(
            @RequestParam(required = false) Long amount1,
            @RequestParam(required = false) Long amount2,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date1,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date2,
            @RequestParam(required = false) String type
    ) {
        return tranService.getFilteredTransactions(amount1, amount2, date1, date2, type);
    }


    @GetMapping("/transactions")
    public List<Transaction> getAll()
    {
        return tranService.getAllTransaction();
    }

}
