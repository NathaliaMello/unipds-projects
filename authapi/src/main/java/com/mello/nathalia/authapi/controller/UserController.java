package com.mello.nathalia.authapi.controller;

import com.mello.nathalia.authapi.model.User;
import com.mello.nathalia.authapi.security.MyToken;
import com.mello.nathalia.authapi.service.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<MyToken> login(@RequestBody User user) {
        return ResponseEntity.ok().body(userService.userLogin(user));
    }

    @PostMapping("/users")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return ResponseEntity.status(201).body(userService.addUser(user));
    }

    @GetMapping("/users/{username}")
    public ResponseEntity<User> getUserByUsername(String username) {
        return ResponseEntity.ok().body(userService.getUserByUsername(username));
    }
}
