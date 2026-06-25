package com.wushu.wushu.service.training.impl;

import com.wushu.wushu.dto.training.HallDto;
import com.wushu.wushu.entity.training.Hall;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.training.HallRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.training.HallService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class HallServiceImpl extends BaseServiceImpl<Integer, Hall, HallDto, HallRepo> implements HallService {
    protected HallServiceImpl(BaseEntityMapper<HallDto, Hall> mapper, HallRepo repo) {
        super(mapper, repo);
    }
}
