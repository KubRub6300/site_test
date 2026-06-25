package com.wushu.wushu.entity.training;

import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(schema = "training", name = "schedule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_hall", nullable = false)
    private Hall hall;

    @ManyToOne
    @JoinColumn(name = "id_trainer", nullable = false)
    private Trainer trainer;

    @ManyToOne
    @JoinColumn(name = "id_training_type", nullable = false)
    private TrainingType trainingType;

    @Enumerated
    @Column(nullable = false)
    private DayOfWeek dayOfWeek; // 0-6

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    private Integer maxStudents;

    private boolean active = true;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Schedule schedule)) return false;
        return id != null && id.equals(schedule.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}