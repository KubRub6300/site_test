package com.wushu.wushu.controller.training;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.training.LocationDto;
import com.wushu.wushu.entity.training.Location;
import com.wushu.wushu.service.training.LocationService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/location")
public class LocationController extends BaseController<Integer, Location, LocationDto, LocationService> {

    public LocationController(LocationService service) {
        super(service);
    }
}
