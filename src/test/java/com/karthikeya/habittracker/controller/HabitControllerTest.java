package com.karthikeya.habittracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;
import com.karthikeya.habittracker.constant.enums.HabitStatus;
import com.karthikeya.habittracker.service.HabitService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class HabitControllerTest {

    @Mock
    private HabitService habitService;

    @InjectMocks
    private HabitController habitController;

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders
                .standaloneSetup(habitController)
                .build();

        objectMapper = new ObjectMapper();
    }

    @Test
    void testCreateHabit() throws Exception {

        HabitRequestDto request = new HabitRequestDto();
        request.setTitle("Exercise");
        request.setDescription("Exercise for 30 minutes");
        request.setTargetDays(7);

        HabitResponseDto response = HabitResponseDto.builder()
                .id(1L)
                .title("Exercise")
                .description("Exercise for 30 minutes")
                .targetDays(7)
                .completedDays(0)
                .status(HabitStatus.ACTIVE)
                .build();

        when(habitService.createHabit(any(HabitRequestDto.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post("/api/habits")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Exercise"))
                .andExpect(jsonPath("$.targetDays").value(7))
                .andExpect(jsonPath("$.completedDays").value(0))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        verify(habitService)
                .createHabit(any(HabitRequestDto.class));
    }
}