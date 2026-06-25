package com.wushu.wushu.controller.training;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.training.TrainerDto;
import com.wushu.wushu.entity.training.Trainer;
import com.wushu.wushu.service.training.TrainerService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trainer")
public class TrainerController extends BaseController<Integer, Trainer, TrainerDto, TrainerService> {

    public TrainerController(TrainerService service) {
        super(service);
    }
}
