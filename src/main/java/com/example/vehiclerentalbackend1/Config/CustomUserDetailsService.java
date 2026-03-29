package com.example.vehiclerentalbackend1.Config;

import com.example.vehiclerentalbackend1.Models.User;
import com.example.vehiclerentalbackend1.Models.UserDetailsImpl;
import com.example.vehiclerentalbackend1.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserDetailsImpl(user);
    }
}