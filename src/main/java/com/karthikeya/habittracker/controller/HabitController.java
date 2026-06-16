package com.karthikeya.habittracker.controller;

import com.karthikeya.habittracker.dto.DashboardDto;
import com.karthikeya.habittracker.dto.HabitProgressDto;
import com.karthikeya.habittracker.dto.HabitRequestDto;
import com.karthikeya.habittracker.dto.HabitResponseDto;
import com.karthikeya.habittracker.service.HabitService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    @PostMapping
    public ResponseEntity<HabitResponseDto> createHabit(@Valid @RequestBody HabitRequestDto dto) {

        return new ResponseEntity<>(habitService.createHabit(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HabitResponseDto>> getMyHabits() {

        return ResponseEntity.ok(habitService.getMyHabits());
    }

    @PatchMapping("/{id}/progress")
    public ResponseEntity<HabitResponseDto> updateProgress(@PathVariable Long id,@Valid @RequestBody HabitProgressDto dto) {

        return ResponseEntity.ok(habitService.updateProgress(id, dto.getCompletedDays()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHabit(@PathVariable Long id) {

        habitService.deleteHabit(id);

        return ResponseEntity.ok("Habit deleted successfully");
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDto> getDashboard() {

        return ResponseEntity.ok(habitService.getDashboard());
    }
}