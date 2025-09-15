package com.kvcapp.event.service;

import com.kvcapp.event.entity.AppUser;
import com.kvcapp.event.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public AppUser register(String email, String password, String fullName, String preferredLanguage) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }
        AppUser u = new AppUser(UUID.randomUUID().toString());
        u.setEmail(email);
        u.setPassword(password); // NOTE: plain text for demo only
        u.setFullName(fullName);
        u.setPreferredLanguage(preferredLanguage);
        u.setRole("USER");
        return userRepository.save(u);
    }

    public Optional<AppUser> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
