package com.mello.nathalia.account.service.impl;

import com.mello.nathalia.account.dto.TransferRequest;
import com.mello.nathalia.account.exception.InvalidAccountException;
import com.mello.nathalia.account.model.Account;
import com.mello.nathalia.account.model.Transaction;
import com.mello.nathalia.account.repository.AccountRepository;
import com.mello.nathalia.account.repository.TransactionRepository;
import com.mello.nathalia.account.service.ITransferService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransferServiceImpl implements ITransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransferServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    @Transactional
    public Transaction transferValues(TransferRequest transferRequest) {
        Account source = accountRepository.findById(transferRequest.debitAccountNumber()).orElseThrow(
                () -> new InvalidAccountException("Account #" + transferRequest.debitAccountNumber() + " does not exists")
        );

        Account destination = accountRepository.findById(transferRequest.creditAccountNumber()).orElseThrow(
                () -> new InvalidAccountException("Account #" + transferRequest.creditAccountNumber() + " does not exists")
        );

        destination.setBalance(destination.getBalance() + transferRequest.amount());
        accountRepository.save(destination);
        source.setBalance(source.getBalance() - transferRequest.amount());
        accountRepository.save(source);
        Transaction transaction = new Transaction();
        transaction.setDebitAccount(source);
        transaction.setCreditAccount(destination);
        transaction.setAmount(transferRequest.amount());
        transaction.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }
}
