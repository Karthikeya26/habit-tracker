package com.karthikeya.habittracker.service;

import com.karthikeya.habittracker.dto.DashboardDto;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;

import java.util.List;

public interface HabitService {

    HabitResponseDto createHabit(
            HabitRequestDto dto);

    List<HabitResponseDto> getMyHabits();

    HabitResponseDto updateProgress(
            Long habitId,
            Integer completedDays);

    void deleteHabit(Long habitId);

    DashboardDto getDashboard();
}