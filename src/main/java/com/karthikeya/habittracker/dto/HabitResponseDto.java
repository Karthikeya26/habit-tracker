package com.karthikeya.habittracker.dto;

import com.karthikeya.habittracker.constant.enums.HabitStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HabitResponseDto {

    private Long id;

    private String title;

    private String description;

    private Integer targetDays;

    private Integer completedDays;

    private HabitStatus status;
}