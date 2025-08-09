package com.aniket.Bank_System_API.Repositry;

import com.aniket.Bank_System_API.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction,Long> {

//    @Query("select t from transactions t where t.amount>:amount")
//    @Query(value = "select * from transactions where amount>=:amount",nativeQuery = true)
//    public List<Transaction> getAllAbove(@Param("amount") Long amount);
//
//    @Query(value = "select * from transactions where amount<=:amount",nativeQuery = true)
//    public List<Transaction> getAllBelow(@Param("amount") Long amount);
//
//    @Query(value = "select * from transactions where amount between :amount1 and :amount2",nativeQuery = true)
//    public List<Transaction> getAllBetween(@Param("amount1") long amount1, @Param("amount2") long amount2);
//
//    @Query(value = "select * from transactions where 'date' between :date1 and :date2",nativeQuery = true)
//    public List<Transaction> getTransactionBetweenDate(@Param("date1") LocalDate from, @Param("date2")  LocalDate to);

    @Query(value = """
    SELECT * FROM transactions 
    WHERE (:amount1 IS NULL OR amount >= :amount1)
      AND (:amount2 IS NULL OR amount <= :amount2)
      AND (:date1 IS NULL OR date >= :date1)
      AND (:date2 IS NULL OR date <= :date2)
      AND (:type IS NULL OR LOWER(transaction_type) = LOWER(:type))
    """, nativeQuery = true)
    List<Transaction> findFilteredTransactions(
            @Param("amount1") Long amount1,
            @Param("amount2") Long amount2,
            @Param("date1") LocalDate date1,
            @Param("date2") LocalDate date2,
            @Param("type") String type
    );


}
