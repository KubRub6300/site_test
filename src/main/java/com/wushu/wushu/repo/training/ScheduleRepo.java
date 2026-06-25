package com.wushu.wushu.repo.training;

import com.wushu.wushu.entity.training.Schedule;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepo extends BaseRepo<Schedule, Integer> {
}
