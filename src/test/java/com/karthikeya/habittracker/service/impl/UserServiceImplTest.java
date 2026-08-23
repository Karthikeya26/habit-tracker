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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserServiceImpl userService;


    @Test
    void testRegisterUser_Success() {

        UserRequestDto dto = new UserRequestDto();
        dto.setName("Karthikeya");
        dto.setEmail("karthikeya@gmail.com");
        dto.setPassword("password123");

        User savedUser = User.builder()
                .id(1L)
                .name("Karthikeya")
                .email("karthikeya@gmail.com")
                .password("encodedPassword")
                .build();

        when(userRepository.existsByEmail("karthikeya@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        UserResponseDto response =
                userService.registerUser(dto);

        assertEquals(1L, response.getId());
        assertEquals("Karthikeya", response.getName());
        assertEquals("karthikeya@gmail.com", response.getEmail());

        verify(userRepository)
                .existsByEmail("karthikeya@gmail.com");

        verify(passwordEncoder)
                .encode("password123");

        verify(userRepository)
                .save(any(User.class));
    }


    @Test
    void testRegisterUser_EmailAlreadyExists() {

        UserRequestDto dto = new UserRequestDto();
        dto.setName("Karthikeya");
        dto.setEmail("karthikeya@gmail.com");
        dto.setPassword("password123");

        when(userRepository.existsByEmail("karthikeya@gmail.com"))
                .thenReturn(true);

        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> userService.registerUser(dto)
        );

        verify(userRepository)
                .existsByEmail("karthikeya@gmail.com");

        verify(userRepository, never())
                .save(any(User.class));

        verify(passwordEncoder, never())
                .encode(anyString());
    }


    @Test
    void testLoginUser_Success() {

        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("karthikeya@gmail.com");
        dto.setPassword("password123");

        User user = User.builder()
                .id(1L)
                .name("Karthikeya")
                .email("karthikeya@gmail.com")
                .password("encodedPassword")
                .build();

        when(userRepository.findByEmail("karthikeya@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "password123",
                "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken("karthikeya@gmail.com"))
                .thenReturn("test-jwt-token");

        LoginResponseDto response =
                userService.loginUser(dto);

        assertEquals("Login successful", response.getMessage());
        assertEquals("test-jwt-token", response.getToken());

        verify(userRepository)
                .findByEmail("karthikeya@gmail.com");

        verify(passwordEncoder)
                .matches("password123", "encodedPassword");

        verify(jwtService)
                .generateToken("karthikeya@gmail.com");
    }


    @Test
    void testLoginUser_WrongPassword() {

        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("karthikeya@gmail.com");
        dto.setPassword("wrongPassword");

        User user = User.builder()
                .id(1L)
                .name("Karthikeya")
                .email("karthikeya@gmail.com")
                .password("encodedPassword")
                .build();

        when(userRepository.findByEmail("karthikeya@gmail.com"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                "wrongPassword",
                "encodedPassword"))
                .thenReturn(false);

        assertThrows(
                InvalidCredentialsException.class,
                () -> userService.loginUser(dto)
        );

        verify(userRepository)
                .findByEmail("karthikeya@gmail.com");

        verify(passwordEncoder)
                .matches("wrongPassword", "encodedPassword");

        verify(jwtService, never())
                .generateToken(anyString());
    }


    @Test
    void testLoginUser_EmailNotFound() {

        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("unknown@gmail.com");
        dto.setPassword("password123");

        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                InvalidCredentialsException.class,
                () -> userService.loginUser(dto)
        );

        verify(userRepository)
                .findByEmail("unknown@gmail.com");

        verify(passwordEncoder, never())
                .matches(anyString(), anyString());

        verify(jwtService, never())
                .generateToken(anyString());
    }
}