package com.stdmanagment.school.controller;

import com.stdmanagment.school.dto.AuthResponseDto;
import com.stdmanagment.school.dto.LoginDto;
import com.stdmanagment.school.dto.UserDto;
import com.stdmanagment.school.dto.UserRegistrationDTO;
import com.stdmanagment.school.entity.Role;
import com.stdmanagment.school.entity.User;
import com.stdmanagment.school.repository.UserRepository;
import com.stdmanagment.school.service.JwtService;
import com.stdmanagment.school.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(UserService userService, 
                          UserRepository userRepository,
                          JwtService jwtService,
                          BCryptPasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserRegistrationDTO userDto) {
        UserDto createdUser = userService.registerUser(userDto);
        return ResponseEntity.ok(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> loginUser(@RequestBody LoginDto loginDto) {
        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        AuthResponseDto response = new AuthResponseDto(token, user.getEmail(), user.getRole());
        return ResponseEntity.ok(response);
    }
}
