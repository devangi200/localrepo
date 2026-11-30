package com.JournalEntryController.JournalEntryController.controller;

import com.JournalEntryController.JournalEntryController.Repository.UserRepository;
import com.JournalEntryController.JournalEntryController.entity.User;
import com.JournalEntryController.JournalEntryController.security.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request) {

        if (userRepository.findByUserName(request.userName()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        User user = new User();
        user.setUserName(request.userName());

        // Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(request.password())
        );

        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(
                        "User registered successfully",
                        null
                ));
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.userName(),
                        request.password()
                )
        );

        String token = jwtService.generateToken(
                request.userName()
        );

        return ResponseEntity.ok(
                new AuthResponse(
                        "Login successful",
                        token
                )
        );
    }

    // REQUEST DTO
    public record AuthRequest(
            String userName,
            String password
    ) {}

    // RESPONSE DTO
    public record AuthResponse(
            String message,
            String token
    ) {}
}
