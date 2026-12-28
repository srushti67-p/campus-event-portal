package com.campus.eventportal.service;

import com.campus.eventportal.model.*;
import com.campus.eventportal.repository.*;
import com.campus.eventportal.dto.SignupRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    public UserService(UserRepository users, PasswordEncoder encoder) { this.users = users; this.encoder = encoder; }

    public void register(SignupRequest r) {
        String email = r.getEmail().trim().toLowerCase(), prn = r.getPrn().trim().toUpperCase();
        if (users.existsByEmail(email) || users.existsByPrn(prn))
            throw new IllegalStateException("Email or PRN is already registered");
        users.save(new User(r.getName().trim(), email, prn, encoder.encode(r.getPassword()), Role.STUDENT));
    }
}
