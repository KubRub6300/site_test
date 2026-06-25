package com.wushu.wushu.dto.training;

import com.wushu.wushu.entity.training.Schedule;
import lombok.Value;

import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * DTO for {@link Schedule}
 */
@Value
public class ScheduleDto {
    Integer id;
    Integer hallId;
    String hallName;
    Integer trainerId;
    Integer trainerUserId;
    String trainerUserName;
    Integer trainingTypeId;
    String trainingTypeName;
    DayOfWeek dayOfWeek;
    LocalTime startTime;
    LocalTime endTime;
    Integer maxStudents;
    boolean active;
}