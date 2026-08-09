package com.runner.backend.database.service;

import com.runner.backend.database.entity.DbBankAccount;
import com.runner.backend.database.entity.DbErrand;
import com.runner.backend.database.entity.DbTransaction;
import com.runner.backend.database.entity.DbWalletHistory;
import com.runner.backend.database.repository.BankAccountRepository;
import com.runner.backend.database.repository.TransactionRepository;
import com.runner.backend.database.repository.WalletHistoryRepository;
import com.runner.backend.enums.TransactionType;
import com.runner.backend.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DbBankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final TransactionRepository transactionRepository;
    private final WalletHistoryRepository walletHistoryRepository;

    public DbBankAccount findById(UUID id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bank account not found: " + id));
    }

    @Transactional
    public DbBankAccount deposit(UUID accountId, BigDecimal amount) {
        DbBankAccount account = findById(accountId);
        BigDecimal before = account.getBalance();
        BigDecimal after = before.add(amount);
        account.setBalance(after);

        DbTransaction tx = new DbTransaction();
        tx.setReceiverAccount(account);
        tx.setAmount(amount);
        tx.setType(TransactionType.DEPOSIT);
        transactionRepository.save(tx);

        recordHistory(account, tx, before, after);
        return account;
    }

    @Transactional
    public DbBankAccount withdraw(UUID accountId, BigDecimal amount) {
        DbBankAccount account = findById(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }
        BigDecimal before = account.getBalance();
        BigDecimal after = before.subtract(amount);
        account.setBalance(after);

        DbTransaction tx = new DbTransaction();
        tx.setSenderAccount(account);
        tx.setAmount(amount);
        tx.setType(TransactionType.WITHDRAWAL);
        transactionRepository.save(tx);

        recordHistory(account, tx, before, after);
        return account;
    }

    @Transactional
    public void transferForErrand(DbBankAccount from, DbBankAccount to, BigDecimal amount, DbErrand errand) {
        if (from.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance for errand payout");
        }
        BigDecimal fromBefore = from.getBalance();
        from.setBalance(fromBefore.subtract(amount));
        BigDecimal toBefore = to.getBalance();
        to.setBalance(toBefore.add(amount));

        DbTransaction tx = new DbTransaction();
        tx.setErrand(errand);
        tx.setSenderAccount(from);
        tx.setReceiverAccount(to);
        tx.setAmount(amount);
        tx.setType(TransactionType.ERRAND_PAYMENT);
        transactionRepository.save(tx);

        recordHistory(from, tx, fromBefore, from.getBalance());
        recordHistory(to, tx, toBefore, to.getBalance());
    }

    @Transactional
    public void refund(DbBankAccount from, DbBankAccount to, BigDecimal amount, DbErrand errand) {
        if (from.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance to refund");
        }
        BigDecimal fromBefore = from.getBalance();
        from.setBalance(fromBefore.subtract(amount));
        BigDecimal toBefore = to.getBalance();
        to.setBalance(toBefore.add(amount));

        DbTransaction tx = new DbTransaction();
        tx.setErrand(errand);
        tx.setSenderAccount(from);
        tx.setReceiverAccount(to);
        tx.setAmount(amount);
        tx.setType(TransactionType.REFUND);
        transactionRepository.save(tx);

        recordHistory(from, tx, fromBefore, from.getBalance());
        recordHistory(to, tx, toBefore, to.getBalance());
    }

    private void recordHistory(DbBankAccount account, DbTransaction tx, BigDecimal before, BigDecimal after) {
        DbWalletHistory history = new DbWalletHistory();
        history.setBankAccount(account);
        history.setTransaction(tx);
        history.setBalanceBefore(before);
        history.setBalanceAfter(after);
        walletHistoryRepository.save(history);
    }
}
