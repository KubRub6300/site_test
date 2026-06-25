package com.wushu.wushu.service.training.impl;

import com.wushu.wushu.dto.training.LocationDto;
import com.wushu.wushu.entity.training.Location;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.training.LocationRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.training.LocationService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class LocationServiceImpl extends BaseServiceImpl<Integer, Location, LocationDto, LocationRepo> implements LocationService {
    protected LocationServiceImpl(BaseEntityMapper<LocationDto, Location> mapper, LocationRepo repo) {
        super(mapper, repo);
    }
}
