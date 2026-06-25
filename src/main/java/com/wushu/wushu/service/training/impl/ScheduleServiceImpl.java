package com.wushu.wushu.service.training.impl;

import com.wushu.wushu.dto.training.ScheduleDto;
import com.wushu.wushu.entity.training.Schedule;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.training.ScheduleRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.training.ScheduleService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ScheduleServiceImpl extends BaseServiceImpl<Integer, Schedule, ScheduleDto, ScheduleRepo> implements ScheduleService {
    protected ScheduleServiceImpl(BaseEntityMapper<ScheduleDto, Schedule> mapper, ScheduleRepo repo) {
        super(mapper, repo);
    }
}
