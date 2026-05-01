package com.Usermanagement.userManagement.Service;

import com.Usermanagement.userManagement.Entity.UserAuth;
import com.Usermanagement.userManagement.Repository.UserAuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserAuthRepository authRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔐 CREATE USER (Signup type)
    public UserAuth createAuth(UserAuth auth) {

        // 🔴 Check username already exists
        if (authRepo.findByUsername(auth.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        // 🔐 Encrypt password
        auth.setPassword(passwordEncoder.encode(auth.getPassword()));

        // 💾 Save in DB
        return authRepo.save(auth);
    }

    // 🔍 Get auth by ID
    public UserAuth getById(Long id) {
        return authRepo.findById(id).orElse(null);
    }

    // 🔐 Verify password (future use)
    public boolean verifyPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
