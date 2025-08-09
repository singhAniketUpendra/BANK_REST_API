package com.aniket.Bank_System_API.Controller;

import com.aniket.Bank_System_API.Entity.Account;
import com.aniket.Bank_System_API.Service.impl.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;
import java.util.Optional;

@RestController
public class AccountController {

    @Autowired
    AccountService accService;

   @PostMapping("/account")
   @PreAuthorize("hasRole('ADMIN')")
    public String createNewAccount(@RequestBody Account account)
   {
       return accService.createAccount(account);
   }

    @GetMapping("/account/{id}")
    public ResponseEntity<?> getAccount(@PathVariable Long id) {
        Optional<Account> acc = accService.getByAccount(id);
        if (acc.isPresent()) {
            return ResponseEntity.ok(acc.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Account not found with ID: " + id);
        }
    }

    @GetMapping("/account")
    public ResponseEntity<List<Account>> getAccount() {
        List<Account> acc = accService.getAllAccount();
        return ResponseEntity.ok(acc);

    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/deposit/{id}/{deposit}")
    public String depositAmount(@PathVariable long id, @PathVariable double deposit)
    {
        return "Now current amount is "+accService.deposit(id,deposit) + " after depositing " +
                deposit + " in account number " + id;
    }

    @PutMapping("/withdraw/{id}/{withdraw}")
    @PreAuthorize("hasRole('ADMIN')")
    public String withdrawAmount(@PathVariable long id, @PathVariable double withdraw)
    {
        return "Now current amount is "+accService.withdraw(id,withdraw) + " after withdrawal of " +
                withdraw + " in account number " + id;
    }


    @DeleteMapping("/account/{id}")
    @PreAuthorize("hasRole('ADMIN')")

    public String deleteById(@PathVariable long id)
    {
        return accService.deleteById(id);
    }

    @DeleteMapping("/account")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteAll()
    {
        return accService.deleteAll();
    }











}
