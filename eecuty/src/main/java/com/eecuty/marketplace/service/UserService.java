
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.User;
import com.eecuty.marketplace.repository.InMemoryUserRepository;

import java.util.Optional;

public class UserService {
    private final InMemoryUserRepository userRepo;

    public UserService(InMemoryUserRepository repo) {
        this.userRepo = repo;
    }

    public User register(User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            throw new IllegalArgumentException("username and password required");
        }
        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("username already exists");
        }
        return userRepo.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    public Optional<User> findById(String id) {
        return userRepo.findById(id);
    }
}
