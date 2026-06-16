package com.karthikeya.habittracker.service.impl;

import com.karthikeya.habittracker.dto.LoginRequestDto;
import com.karthikeya.habittracker.dto.LoginResponseDto;
import com.karthikeya.habittracker.dto.UserRequestDto;
import com.karthikeya.habittracker.dto.UserResponseDto;
import com.karthikeya.habittracker.entity.User;
import com.karthikeya.habittracker.exception.InvalidCredentialsException;
import com.karthikeya.habittracker.exception.ResourceAlreadyExistsException;
import com.karthikeya.habittracker.repository.UserRepository;
import com.karthikeya.habittracker.security.JwtService;
import com.karthikeya.habittracker.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public UserResponseDto registerUser(UserRequestDto dto) {

        if(userRepository.existsByEmail(dto.getEmail())){
            throw new ResourceAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        return UserResponseDto.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .build();
    }

    @Override
    public LoginResponseDto loginUser(LoginRequestDto dto) {
        User user = userRepository
                .findByEmail(dto.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        boolean isPasswordValid = passwordEncoder.matches(dto.getPassword(), user.getPassword());

        if (!isPasswordValid) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return LoginResponseDto.builder()
                .message("Login successful")
                .token(token)
                .build();
    }

}
