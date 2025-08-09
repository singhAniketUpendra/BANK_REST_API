package com.aniket.Bank_System_API.Service.impl;

import com.aniket.Bank_System_API.Entity.Account;
import com.aniket.Bank_System_API.Entity.Transaction;
import com.aniket.Bank_System_API.Repositry.AccountRepo;
import com.aniket.Bank_System_API.Repositry.TransactionRepo;
import com.aniket.Bank_System_API.Service.AccountServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService implements AccountServiceInterface {

    @Autowired
    AccountRepo accRepo;

    @Autowired
    TransactionRepo tranRepo;

    @Override
    public String createAccount(Account account) {
        accRepo.save(account);
        return "A new Account has been created for number "+account.getAccount_number();
    }

    @Override
    public Optional<Account> getByAccount(Long account_number) {
        return accRepo.findById(account_number);
    }

    @Override
    public List<Account> getAllAccount() {
        return accRepo.findAll();
    }


    @Override
    public long deposit(Long account_number, Double amount) {
       Optional<Account> acc = accRepo.findById(account_number) ;
       double newBalance = 0;
       if(acc.isPresent())
       {
           Account account = acc.get();
           newBalance = account.getAmount() + amount;
           account.setAmount(newBalance);
           accRepo.save(account);
           Transaction transaction = new Transaction();
           transaction.setAccountNumber(account.getAccount_number());
           transaction.setTransactionType("Deposit");
           transaction.setAmount(amount);
           tranRepo.save(transaction);
       }
        return (long) newBalance;
    }

    @Override
    public long withdraw(Long account_number, Double amount) {
        Optional<Account> acc = accRepo.findById(account_number);
        long newAmount = 0;
        if(acc.isPresent())
        {
            Account account = acc.get();
            if(account.getAmount()>=amount) {
                newAmount = (long)(account.getAmount() - amount);
                account.setAmount(newAmount);
                accRepo.save(account);
                Transaction transaction = new Transaction();
                transaction.setAccountNumber(account.getAccount_number());
                transaction.setTransactionType("Withdraw");
                transaction.setAmount(amount);
                tranRepo.save(transaction);
            }
        }

        return newAmount;

    }

    @Override
    public String deleteById(Long account_number)
    {
        accRepo.deleteById(account_number);
        return "Account number : " + account_number + " is sucessfully deleetd";
    }

    @Override
    public String deleteAll()
    {
        accRepo.deleteAll();
        return "All account has been deleted sucessfully";
    }




}
