package com.sangbas.rental.application;

import java.util.UUID;

import com.sangbas.rental.domain.entity.User;
import com.sangbas.rental.domain.repository.UserRepository;

public class UserUseCase {
    private final UserRepository userRepository;

    // Dependency Injection via Constructor
    public UserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong!");
        }
        
        String generatedId = UUID.randomUUID().toString();
        User newUser = new User(generatedId, name);
        userRepository.save(newUser);
        
        return newUser;
    }

    public User findUserById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID tidak boleh kosong!");
        }
        return userRepository.findById(id.trim());
    }
}
