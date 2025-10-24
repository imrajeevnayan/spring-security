package com.security.springsecuritydemo.service;

import com.security.springsecuritydemo.model.User;

public interface UserService {
    User findByUsername(String username);
    void saveUser(User user);

}
