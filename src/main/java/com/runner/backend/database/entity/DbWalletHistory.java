package com.runner.backend.database.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "wallet_history")
public class DbWalletHistory extends DbBaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "bank_account_id")
    private DbBankAccount bankAccount;

    @ManyToOne
    @JoinColumn(name = "transaction_id")
    private DbTransaction transaction;

    @Column(nullable = false)
    private BigDecimal balanceBefore;

    @Column(nullable = false)
    private BigDecimal balanceAfter;
}