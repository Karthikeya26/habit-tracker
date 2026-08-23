package com.karthikeya.habittracker.entity;

import com.karthikeya.habittracker.constant.enums.HabitStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "habits")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Integer targetDays;

    private Integer completedDays;

    @Enumerated(EnumType.STRING)
    private HabitStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}