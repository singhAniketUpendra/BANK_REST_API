package com.aniket.Bank_System_API.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="Account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long account_number;

    @Column(nullable = false)
    private String holder_name;

    @Column(nullable = false)
    private double amount;

    @CreationTimestamp
    @Column
    private LocalDateTime creation_date;

    public Account() {
    }

    public Account(long account_number, String holder_name, double amount, LocalDateTime creation_date) {
        this.account_number = account_number;
        this.holder_name = holder_name;
        this.amount = amount;
        this.creation_date = creation_date;
    }

    public long getAccount_number() {
        return account_number;
    }

    public void setAccount_number(long account_number) {
        this.account_number = account_number;
    }

    public String getHolder_name() {
        return holder_name;
    }

    public void setHolder_name(String holder_name) {
        this.holder_name = holder_name;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getCreation_date() {
        return creation_date;
    }

    public void setCreation_date(LocalDateTime creation_date) {
        this.creation_date = creation_date;
    }
}
