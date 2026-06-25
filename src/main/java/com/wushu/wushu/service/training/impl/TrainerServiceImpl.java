package com.wushu.wushu.service.training.impl;

import com.wushu.wushu.dto.training.TrainerDto;
import com.wushu.wushu.entity.training.Trainer;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.training.TrainerRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.training.TrainerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TrainerServiceImpl extends BaseServiceImpl<Integer, Trainer, TrainerDto, TrainerRepo> implements TrainerService {
    protected TrainerServiceImpl(BaseEntityMapper<TrainerDto, Trainer> mapper, TrainerRepo repo) {
        super(mapper, repo);
    }
}
