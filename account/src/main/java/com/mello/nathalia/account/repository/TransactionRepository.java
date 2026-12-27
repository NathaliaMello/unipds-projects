package com.mello.nathalia.account.repository;

import com.mello.nathalia.account.model.Transaction;
import org.springframework.data.repository.ListCrudRepository;

public interface TransactionRepository extends ListCrudRepository<Transaction, Integer> {
}
