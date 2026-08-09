package com.runner.backend.database.entity;

import com.runner.backend.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "transactions")
public class DbTransaction extends DbBaseEntity {

    @ManyToOne
    @JoinColumn(name = "errand_id")
    private DbErrand errand;

    @ManyToOne
    @JoinColumn(name = "sender_account_id")
    private DbBankAccount senderAccount;

    @ManyToOne
    @JoinColumn(name = "receiver_account_id")
    private DbBankAccount receiverAccount;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;
}