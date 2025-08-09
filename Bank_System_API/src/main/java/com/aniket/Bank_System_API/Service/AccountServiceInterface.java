package com.aniket.Bank_System_API.Service;

import com.aniket.Bank_System_API.Entity.Account;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AccountServiceInterface {

    public String createAccount(Account account);
    public Optional<Account> getByAccount(Long account_number);
    public List<Account> getAllAccount();
    public long deposit(Long account_number, Double amount);
    public long withdraw(Long account_number, Double amount);
    public String deleteById(Long account_number);
    public String deleteAll();
}
