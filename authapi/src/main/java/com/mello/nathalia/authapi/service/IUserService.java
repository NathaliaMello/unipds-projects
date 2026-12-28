package com.mello.nathalia.authapi.service;

import com.mello.nathalia.authapi.model.User;
import com.mello.nathalia.authapi.security.MyToken;

public interface IUserService {

    public MyToken userLogin(User user);
    public User addUser(User user);
    public User getUserByUsername(String username);

}
