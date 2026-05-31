package com.example.demo.service;

import java.util.Optional;

import com.example.demo.model.User;

public interface UserService {
    User findByUsername(String username);
    void register(User user);
    void saveOAuthUser(User user);  
    Optional<User> findByEmail(String email); 
}

