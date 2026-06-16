package com.karthikeya.habittracker.service.impl;

import com.karthikeya.habittracker.dto.DashboardDto;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;
import com.karthikeya.habittracker.entity.Habit;
import com.karthikeya.habittracker.exception.UnauthorizedException;
import com.karthikeya.habittracker.repository.HabitRepository;
import com.karthikeya.habittracker.service.HabitService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitServiceImpl implements HabitService {

    private final HabitRepository habitRepository;

    public HabitServiceImpl(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

    @Override
    public HabitResponseDto createHabit(HabitRequestDto dto) {

        String userEmail =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Habit habit = Habit.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .targetDays(dto.getTargetDays())
                .completedDays(0)
                .status("ACTIVE")
                .userEmail(userEmail)
                .build();

        Habit savedHabit =
                habitRepository.save(habit);

        return HabitResponseDto.builder()
                .id(savedHabit.getId())
                .title(savedHabit.getTitle())
                .description(savedHabit.getDescription())
                .targetDays(savedHabit.getTargetDays())
                .completedDays(savedHabit.getCompletedDays())
                .status(savedHabit.getStatus())
                .build();
    }

    @Override
    public List<HabitResponseDto> getMyHabits() {

        String userEmail =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        List<Habit> habits =
                habitRepository.findByUserEmail(userEmail);

        return habits.stream()
                .map(habit -> HabitResponseDto.builder()
                        .id(habit.getId())
                        .title(habit.getTitle())
                        .description(habit.getDescription())
                        .targetDays(habit.getTargetDays())
                        .completedDays(habit.getCompletedDays())
                        .status(habit.getStatus())
                        .build())
                .toList();
    }

    @Override
    public HabitResponseDto updateProgress(Long habitId, Integer completedDays) {

        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        String userEmail = SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName();

        if (!habit.getUserEmail().equals(userEmail)) {
            throw new UnauthorizedException("Access denied");
        }

        habit.setCompletedDays(completedDays);

        if (completedDays >= habit.getTargetDays()) {
            habit.setStatus("COMPLETED");
        }

        Habit savedHabit = habitRepository.save(habit);

        return HabitResponseDto.builder()
                .id(savedHabit.getId())
                .title(savedHabit.getTitle())
                .description(savedHabit.getDescription())
                .targetDays(savedHabit.getTargetDays())
                .completedDays(savedHabit.getCompletedDays())
                .status(savedHabit.getStatus())
                .build();
    }

    @Override
    public void deleteHabit(Long habitId) {

        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        String userEmail = SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName();

        if (!habit.getUserEmail().equals(userEmail)) {
            throw new UnauthorizedException("Access denied");
        }

        habitRepository.delete(habit);
    }

    @Override
    public DashboardDto getDashboard() {

        String userEmail = SecurityContextHolder.getContext()
                                                .getAuthentication()
                                                .getName();

        long total = habitRepository.countByUserEmail(userEmail);

        long active = habitRepository.countByUserEmailAndStatus(userEmail, "ACTIVE");

        long completed = habitRepository.countByUserEmailAndStatus(userEmail, "COMPLETED");

        return DashboardDto.builder()
                .totalHabits(total)
                .activeHabits(active)
                .completedHabits(completed)
                .build();
    }
}