package com.wushu.wushu.controller.training;

import com.wushu.wushu.controller.BaseReadController;
import com.wushu.wushu.dto.training.TrainingTypeDto;
import com.wushu.wushu.entity.training.TrainingType;
import com.wushu.wushu.service.training.TrainingTypeService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/training-type")
public class TrainingTypeController extends BaseReadController<Integer, TrainingType, TrainingTypeDto, TrainingTypeService> {

    public TrainingTypeController(TrainingTypeService service) {
        super(service);
    }
}
