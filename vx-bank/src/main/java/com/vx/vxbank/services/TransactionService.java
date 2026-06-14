package com.vx.vxbank.services;

import com.vx.vxbank.entities.Account;
import com.vx.vxbank.entities.Transaction;
import com.vx.vxbank.enums.TransactionType;
import com.vx.vxbank.repositories.AccountRepository;
import com.vx.vxbank.repositories.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public void transfer(UUID sourceAccountId, UUID destinationAccountId, BigDecimal amount) {
        Account sourceAccount = accountRepository.findById(sourceAccountId)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta origen no encontrada"));

        Account destinationAccount = accountRepository.findById(destinationAccountId)
                .orElseThrow(() -> new IllegalArgumentException("La cuenta destino no existe."));

        executeTransaction(sourceAccount,destinationAccount, amount, TransactionType.TRANSFER);

    }

    @Transactional
    public void fund(UUID destinationAccountId, BigDecimal amount) {

        Account centralBank = accountRepository.findByAccountNumber("0000000000")
                .orElseThrow(() -> new IllegalArgumentException("La cuenta solicitada no existe."));

        Account destinationAccount = accountRepository.findById(destinationAccountId)
                .orElseThrow(() -> new IllegalArgumentException("La cuenta destino no existe."));

        executeTransaction(centralBank, destinationAccount, amount, TransactionType.FUNDING);
    }

    private void executeTransaction(Account sourceAccount, Account destinationAccount, BigDecimal amount, TransactionType transactionType) {

        if (sourceAccount.getBalance().compareTo(amount) < 0 || amount.compareTo(BigDecimal.valueOf(0)) <= 0) {
            throw new RuntimeException("Saldo insuficiente para realizar la operación o cantidad a transferir inválida.");
        }

        sourceAccount.setBalance(sourceAccount.getBalance().subtract(amount));
        destinationAccount.setBalance(destinationAccount.getBalance().add(amount));

        Transaction receipt = new Transaction();

        receipt.setSourceAccount(sourceAccount);
        receipt.setDestinationAccount(destinationAccount);
        receipt.setAmount(amount);
        receipt.setTransactionType(transactionType);

        transactionRepository.save(receipt);
    }
}