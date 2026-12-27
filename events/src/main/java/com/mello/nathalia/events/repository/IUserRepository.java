package com.mello.nathalia.events.repository;

import com.mello.nathalia.events.model.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface IUserRepository extends ListCrudRepository<User, Integer> {

    public Optional<User> findByEmail(String email);
}
