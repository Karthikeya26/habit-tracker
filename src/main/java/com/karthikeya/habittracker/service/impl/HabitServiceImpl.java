package com.karthikeya.habittracker.service.impl;

import com.karthikeya.habittracker.constant.enums.HabitStatus;
import com.karthikeya.habittracker.dto.DashboardDto;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;
import com.karthikeya.habittracker.dto.HabitUpdateRequestDto;
import com.karthikeya.habittracker.entity.Habit;
import com.karthikeya.habittracker.entity.User;
import com.karthikeya.habittracker.exception.ResourceNotFoundException;
import com.karthikeya.habittracker.exception.UnauthorizedException;
import com.karthikeya.habittracker.repository.HabitRepository;
import com.karthikeya.habittracker.repository.UserRepository;
import com.karthikeya.habittracker.service.HabitService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitServiceImpl implements HabitService {

    private final HabitRepository habitRepository;
    private final UserRepository userRepository;

    public HabitServiceImpl(HabitRepository habitRepository,
                            UserRepository userRepository) {

        this.habitRepository = habitRepository;
        this.userRepository = userRepository;
    }

    @Override
    public HabitResponseDto createHabit(HabitRequestDto dto) {

        String email = getCurrentUserEmail();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Habit habit = Habit.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .targetDays(dto.getTargetDays())
                .completedDays(0)
                .status(HabitStatus.ACTIVE)
                .user(user)
                .build();

        Habit savedHabit = habitRepository.save(habit);

        return mapToResponse(savedHabit);
    }

    @Override
    public List<HabitResponseDto> getMyHabits() {

        String userEmail = getCurrentUserEmail();

        List<Habit> habits = habitRepository.findByUser_Email(userEmail);

        return habits.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public HabitResponseDto getHabitById(Long id) {

        Habit habit = getHabitForCurrentUser(id);

        return mapToResponse(habit);
    }

    @Override
    public HabitResponseDto updateProgress(Long habitId, Integer completedDays) {

        Habit habit = getHabitForCurrentUser(habitId);

        habit.setCompletedDays(completedDays);

        if (completedDays >= habit.getTargetDays()) {
            habit.setStatus(HabitStatus.COMPLETED);
        }

        Habit savedHabit = habitRepository.save(habit);

        return mapToResponse(savedHabit);
    }

    @Override
    public HabitResponseDto updateHabit(
            Long id,
            HabitUpdateRequestDto dto) {

        Habit habit = getHabitForCurrentUser(id);

        habit.setTitle(dto.getTitle());
        habit.setDescription(dto.getDescription());
        habit.setTargetDays(dto.getTargetDays());

        Habit updatedHabit =
                habitRepository.save(habit);

        return mapToResponse(updatedHabit);
    }

    @Override
    public void deleteHabit(Long habitId) {

        Habit habit = getHabitForCurrentUser(habitId);

        habitRepository.delete(habit);
    }

    @Override
    public DashboardDto getDashboard() {

        String userEmail =getCurrentUserEmail();

        long total = habitRepository.countByUser_Email(userEmail);

        long active = habitRepository.countByUser_EmailAndStatus(userEmail, HabitStatus.ACTIVE);

        long completed = habitRepository.countByUser_EmailAndStatus(userEmail, HabitStatus.COMPLETED);

        return DashboardDto.builder()
                .totalHabits(total)
                .activeHabits(active)
                .completedHabits(completed)
                .build();
    }

    private Habit getHabitForCurrentUser(Long id) {

        String userEmail = getCurrentUserEmail();

        Habit habit = habitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Habit not found with id: " + id));

        if (!habit.getUser().getEmail().equals(userEmail)) {
            throw new UnauthorizedException("Access denied");
        }

        return habit;
    }

    private HabitResponseDto mapToResponse(Habit habit) {

        return HabitResponseDto.builder()
                .id(habit.getId())
                .title(habit.getTitle())
                .description(habit.getDescription())
                .targetDays(habit.getTargetDays())
                .completedDays(habit.getCompletedDays())
                .status(habit.getStatus())
                .build();
    }

    private String getCurrentUserEmail() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }
}