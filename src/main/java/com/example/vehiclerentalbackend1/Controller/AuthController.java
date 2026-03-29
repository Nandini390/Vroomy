package com.example.vehiclerentalbackend1.Controller;

import com.example.vehiclerentalbackend1.Models.JwtRequest;
import com.example.vehiclerentalbackend1.Models.JwtResponse;
import com.example.vehiclerentalbackend1.Models.SignupRequest;
import com.example.vehiclerentalbackend1.Models.User;
import com.example.vehiclerentalbackend1.Security.JwtHelper;
import com.example.vehiclerentalbackend1.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtHelper helper;

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager manager;

    @PostMapping("/auth/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {

        this.doAuthenticate(request.getUsername(), request.getPassword());

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = helper.generateToken(userDetails);

        JwtResponse response = JwtResponse.builder()
                .jwtToken(token)
                .username(userDetails.getUsername()).build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private void doAuthenticate(String username, String password) {

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, password);
        manager.authenticate(authentication);

    }

    @PostMapping("/auth/signup")
    public ResponseEntity<JwtResponse> signup(@RequestBody SignupRequest req){

        User user = userService.registerUser(req);

        // load user
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(user.getUsername());

        // generate token
        String token = helper.generateToken(userDetails);

        // return same response as login
        JwtResponse response = JwtResponse.builder()
                .jwtToken(token)
                .username(userDetails.getUsername())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/test")
    public String greet(){
        return "Hi there";
    }

}
