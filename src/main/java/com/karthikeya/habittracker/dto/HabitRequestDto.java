package com.karthikeya.habittracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HabitRequestDto {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Integer targetDays;
}