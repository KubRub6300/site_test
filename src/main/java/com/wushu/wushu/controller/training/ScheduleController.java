package com.wushu.wushu.controller.training;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.training.ScheduleDto;
import com.wushu.wushu.entity.training.Schedule;
import com.wushu.wushu.service.training.ScheduleService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController extends BaseController<Integer, Schedule, ScheduleDto, ScheduleService> {

    public ScheduleController(ScheduleService service) {
        super(service);
    }
}
