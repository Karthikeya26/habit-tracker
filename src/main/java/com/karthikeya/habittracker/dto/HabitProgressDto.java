package com.karthikeya.habittracker.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class HabitProgressDto {

    @Min(1)
    private Integer completedDays;
}