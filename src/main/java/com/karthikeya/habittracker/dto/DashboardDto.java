package com.karthikeya.habittracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDto {

    private Long totalHabits;

    private Long activeHabits;

    private Long completedHabits;
}
