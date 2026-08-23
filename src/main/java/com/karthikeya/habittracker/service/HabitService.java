package com.karthikeya.habittracker.service;

import com.karthikeya.habittracker.dto.DashboardDto;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;
import com.karthikeya.habittracker.dto.HabitUpdateRequestDto;

import java.util.List;

public interface HabitService {

    HabitResponseDto createHabit(
            HabitRequestDto dto);

    List<HabitResponseDto> getMyHabits();

    HabitResponseDto getHabitById(Long id);

    HabitResponseDto updateProgress(
            Long habitId,
            Integer completedDays);

    HabitResponseDto updateHabit(
            Long id,
            HabitUpdateRequestDto dto);

    void deleteHabit(Long habitId);

    DashboardDto getDashboard();
}