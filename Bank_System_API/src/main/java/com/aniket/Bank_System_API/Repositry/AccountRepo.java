package com.aniket.Bank_System_API.Repositry;

import com.aniket.Bank_System_API.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepo extends JpaRepository<Account,Long> {
}
