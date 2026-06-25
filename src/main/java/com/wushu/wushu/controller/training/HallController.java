package com.wushu.wushu.controller.training;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.training.HallDto;
import com.wushu.wushu.entity.training.Hall;
import com.wushu.wushu.service.training.HallService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hall")
public class HallController extends BaseController<Integer, Hall, HallDto, HallService> {

    public HallController(HallService service) {
        super(service);
    }
}
