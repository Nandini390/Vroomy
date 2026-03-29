package com.example.vehiclerentalbackend1.Service;

import com.example.vehiclerentalbackend1.Models.SignupRequest;
import com.example.vehiclerentalbackend1.Models.User;
import com.example.vehiclerentalbackend1.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo r1;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(SignupRequest req) {

        if (r1.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setName(req.getName());
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        return r1.save(user);
    }



}
