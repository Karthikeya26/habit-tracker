package com.karthikeya.habittracker.service;

import com.karthikeya.habittracker.dto.LoginRequestDto;
import com.karthikeya.habittracker.dto.LoginResponseDto;
import com.karthikeya.habittracker.dto.UserRequestDto;
import com.karthikeya.habittracker.dto.UserResponseDto;

public interface UserService {
    UserResponseDto registerUser(UserRequestDto dto);

    LoginResponseDto loginUser(LoginRequestDto dto);
}
