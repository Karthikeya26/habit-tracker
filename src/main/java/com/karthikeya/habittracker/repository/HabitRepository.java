package com.karthikeya.habittracker.repository;

import com.karthikeya.habittracker.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitRepository
        extends JpaRepository<Habit, Long> {

    List<Habit> findByUserEmail(String userEmail);

    long countByUserEmail(String userEmail);

    long countByUserEmailAndStatus(
            String userEmail,
            String status);
}