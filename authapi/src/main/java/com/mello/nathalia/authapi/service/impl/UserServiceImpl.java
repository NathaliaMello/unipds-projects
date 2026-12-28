package com.mello.nathalia.authapi.service.impl;

import com.mello.nathalia.authapi.model.User;
import com.mello.nathalia.authapi.repository.UserRepository;
import com.mello.nathalia.authapi.security.MyToken;
import com.mello.nathalia.authapi.security.TokenUtil;
import com.mello.nathalia.authapi.service.IUserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public MyToken userLogin(User user) {
        User storedUser = repository.findByUsername(user.getUsername()).orElseThrow(
                () -> new UsernameNotFoundException("User not found"));
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if (encoder.matches(user.getPassword(), storedUser.getPassword())) {
            return TokenUtil.encode(storedUser);
        }
        throw new RuntimeException("Invalid credentials");
    }

    @Override
    public User addUser(User user) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));

        return repository.save(user);
    }

    @Override
    public User getUserByUsername(String username) {
        return repository.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException("User not found"));
    }
}
