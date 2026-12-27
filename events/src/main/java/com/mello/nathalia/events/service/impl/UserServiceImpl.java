package com.mello.nathalia.events.service.impl;

import com.mello.nathalia.events.model.User;
import com.mello.nathalia.events.repository.IUserRepository;
import com.mello.nathalia.events.service.IUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {

    private final IUserRepository repository;

    public UserServiceImpl(IUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User addUser(User user) {
        return repository.save(user);
    }

    @Override
    public User getUserById(Integer id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );
    }

    @Override
    public User getUserByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("User not found")
        );
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll();
    }
}
