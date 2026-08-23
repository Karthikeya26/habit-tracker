package com.karthikeya.habittracker.repository;

import com.karthikeya.habittracker.constant.enums.HabitStatus;
import com.karthikeya.habittracker.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitRepository
        extends JpaRepository<Habit, Long> {

    List<Habit> findByUser_Email(String email);

    long countByUser_Email(String email);

    long countByUser_EmailAndStatus(
            String email,
            HabitStatus status);
}