package com.karthikeya.habittracker.service.impl;

import com.karthikeya.habittracker.dto.*;
import com.karthikeya.habittracker.entity.Habit;
import com.karthikeya.habittracker.entity.User;
import com.karthikeya.habittracker.exception.UnauthorizedException;
import com.karthikeya.habittracker.repository.HabitRepository;
import com.karthikeya.habittracker.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.exception.ResourceNotFoundException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.karthikeya.habittracker.constant.enums.HabitStatus;
import com.karthikeya.habittracker.dto.HabitResponseDto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HabitServiceImplTest {

    @Mock
    private HabitRepository habitRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private HabitServiceImpl habitService;

    @BeforeEach
    void setUp() {

    }

    @Test
    void testCreateHabit() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        User user = User.builder()
                .id(1L)
                .name("Karthikeya")
                .email("nalamkarthikeya26@gmail.com")
                .build();

        HabitRequestDto dto = new HabitRequestDto();
        dto.setTitle("Reading");
        dto.setDescription("Reading for 30 minutes");
        dto.setTargetDays(7);

        when(userRepository.findByEmail("nalamkarthikeya26@gmail.com"))
                .thenReturn(java.util.Optional.of(user));

        Habit savedHabit = Habit.builder()
                .id(1L)
                .title("Reading")
                .description("Reading for 30 minutes")
                .targetDays(7)
                .completedDays(0)
                .status(com.karthikeya.habittracker.constant.enums.HabitStatus.ACTIVE)
                .user(user)
                .build();

        when(habitRepository.save(any(Habit.class)))
                .thenReturn(savedHabit);

        HabitResponseDto response = habitService.createHabit(dto);

        org.junit.jupiter.api.Assertions.assertEquals(
                "Reading",
                response.getTitle()
        );

        org.junit.jupiter.api.Assertions.assertEquals(
                7,
                response.getTargetDays()
        );

        org.junit.jupiter.api.Assertions.assertEquals(
                0,
                response.getCompletedDays()
        );

        org.junit.jupiter.api.Assertions.assertEquals(
                com.karthikeya.habittracker.constant.enums.HabitStatus.ACTIVE,
                response.getStatus()
        );

        verify(userRepository).findByEmail("nalamkarthikeya26@gmail.com");

        verify(habitRepository).save(any(Habit.class));
    }

    @Test
    void testCreateHabit_UserNotFound() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "unknown@gmail.com",
                        null
                )
        );

        HabitRequestDto dto = new HabitRequestDto();
        dto.setTitle("Reading");
        dto.setDescription("Reading for 30 minutes");
        dto.setTargetDays(7);

        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> habitService.createHabit(dto)
        );

        verify(userRepository).findByEmail("unknown@gmail.com");

        verify(habitRepository, never()).save(any(Habit.class));
    }

    @Test
    void testGetHabitById_Success() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        User user = User.builder()
                .id(1L)
                .email("nalamkarthikeya26@gmail.com")
                .name("Karthikeya")
                .build();

        Habit habit = Habit.builder()
                .id(1L)
                .title("Reading")
                .description("Reading for 30 minutes")
                .targetDays(7)
                .completedDays(3)
                .status(HabitStatus.ACTIVE)
                .user(user)
                .build();

        when(habitRepository.findById(1L))
                .thenReturn(Optional.of(habit));

        HabitResponseDto response =
                habitService.getHabitById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Reading", response.getTitle());
        assertEquals(7, response.getTargetDays());
        assertEquals(3, response.getCompletedDays());
        assertEquals(HabitStatus.ACTIVE, response.getStatus());

        verify(habitRepository).findById(1L);
    }

    @Test
    void testGetHabitById_NotFound() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        when(habitRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> habitService.getHabitById(99L)
        );

        verify(habitRepository).findById(99L);
    }

    @Test
    void testGetHabitById_Unauthorized() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "user2@gmail.com",
                        null
                )
        );

        User user1 = User.builder()
                .id(1L)
                .email("user1@gmail.com")
                .name("User 1")
                .build();

        Habit habit = Habit.builder()
                .id(1L)
                .title("Reading")
                .description("Reading")
                .targetDays(7)
                .completedDays(2)
                .status(HabitStatus.ACTIVE)
                .user(user1)
                .build();

        when(habitRepository.findById(1L))
                .thenReturn(Optional.of(habit));

        assertThrows(
                UnauthorizedException.class,
                () -> habitService.getHabitById(1L)
        );

        verify(habitRepository).findById(1L);
    }

    @Test
    void testUpdateProgress_CompleteHabit() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        User user = User.builder()
                .id(1L)
                .email("nalamkarthikeya26@gmail.com")
                .build();

        Habit habit = Habit.builder()
                .id(1L)
                .title("Reading")
                .targetDays(7)
                .completedDays(3)
                .status(HabitStatus.ACTIVE)
                .user(user)
                .build();

        when(habitRepository.findById(1L))
                .thenReturn(Optional.of(habit));

        when(habitRepository.save(any(Habit.class)))
                .thenReturn(habit);

        HabitResponseDto response =
                habitService.updateProgress(1L, 7);

        assertEquals(7, response.getCompletedDays());
        assertEquals(HabitStatus.COMPLETED, response.getStatus());

        verify(habitRepository).save(habit);
    }

    @Test
    void testUpdateProgress_RemainsActive() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        User user = User.builder()
                .id(1L)
                .email("nalamkarthikeya26@gmail.com")
                .build();

        Habit habit = Habit.builder()
                .id(1L)
                .title("Reading")
                .targetDays(7)
                .completedDays(2)
                .status(HabitStatus.ACTIVE)
                .user(user)
                .build();

        when(habitRepository.findById(1L))
                .thenReturn(Optional.of(habit));

        when(habitRepository.save(any(Habit.class)))
                .thenReturn(habit);

        HabitResponseDto response =
                habitService.updateProgress(1L, 5);

        assertEquals(5, response.getCompletedDays());
        assertEquals(HabitStatus.ACTIVE, response.getStatus());

        verify(habitRepository).save(habit);
    }

    @Test
    void testDeleteHabit() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        User user = User.builder()
                .id(1L)
                .email("nalamkarthikeya26@gmail.com")
                .build();

        Habit habit = Habit.builder()
                .id(1L)
                .title("Reading")
                .user(user)
                .build();

        when(habitRepository.findById(1L))
                .thenReturn(Optional.of(habit));

        habitService.deleteHabit(1L);

        verify(habitRepository).delete(habit);
    }

    @Test
    void testGetDashboard() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "nalamkarthikeya26@gmail.com",
                        null
                )
        );

        when(habitRepository.countByUser_Email(
                "nalamkarthikeya26@gmail.com"))
                .thenReturn(5L);

        when(habitRepository.countByUser_EmailAndStatus(
                "nalamkarthikeya26@gmail.com",
                HabitStatus.ACTIVE))
                .thenReturn(3L);

        when(habitRepository.countByUser_EmailAndStatus(
                "nalamkarthikeya26@gmail.com",
                HabitStatus.COMPLETED))
                .thenReturn(2L);

        DashboardDto response =
                habitService.getDashboard();

        assertEquals(5L, response.getTotalHabits());
        assertEquals(3L, response.getActiveHabits());
        assertEquals(2L, response.getCompletedHabits());

        verify(habitRepository).countByUser_Email(
                "nalamkarthikeya26@gmail.com");

        verify(habitRepository).countByUser_EmailAndStatus(
                "nalamkarthikeya26@gmail.com",
                HabitStatus.ACTIVE);

        verify(habitRepository).countByUser_EmailAndStatus(
                "nalamkarthikeya26@gmail.com",
                HabitStatus.COMPLETED);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    
}