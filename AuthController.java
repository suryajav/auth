package com.autho.autho.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.autho.autho.dtio.AuthRequest;
import com.autho.autho.dtio.AuthResponse;
import com.autho.autho.entity.User;
import com.autho.autho.jwtutility.JwtUtil;
import com.autho.autho.repository.UserRepository;
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest req) {
        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole("ROLE_USER");
        repo.save(user);
        return "User registered";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {

        User user = repo.findByUsername(req.getUsername())
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        if (encoder.matches(req.getPassword(), user.getPassword())) {
            String token = jwtUtil.generateToken(user.getUsername());
            return new AuthResponse(token);
        }

        throw new RuntimeException("Invalid credentials");
    }
}
