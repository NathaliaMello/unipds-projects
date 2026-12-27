package com.mello.nathalia.account.repository;

import com.mello.nathalia.account.model.Account;
import org.springframework.data.repository.ListCrudRepository;

public interface AccountRepository extends ListCrudRepository<Account, Integer> {
}
