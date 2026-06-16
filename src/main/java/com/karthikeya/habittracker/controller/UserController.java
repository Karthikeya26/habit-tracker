package com.karthikeya.habittracker.controller;

import com.karthikeya.habittracker.dto.*;
import com.karthikeya.habittracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody UserRequestDto dto) {
        UserResponseDto savedUser = userService.registerUser(dto);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(
            @Valid @RequestBody LoginRequestDto dto) {

        return ResponseEntity.ok(userService.loginUser(dto));
    }

    @GetMapping("/me")
    public String currentUser() {

        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }




}
