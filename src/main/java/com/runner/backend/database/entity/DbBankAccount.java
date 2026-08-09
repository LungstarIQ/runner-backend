package com.runner.backend.database.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "bank_accounts")
public class DbBankAccount extends DbBaseEntity {

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private DbCustomer customer;

    @OneToOne
    @JoinColumn(name = "runner_id")
    private DbRunner runner;

    @Version
    private Long version;
}
