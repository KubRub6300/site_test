package com.wushu.wushu.service.training.impl;

import com.wushu.wushu.dto.training.TrainingTypeDto;
import com.wushu.wushu.entity.training.TrainingType;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.training.TrainingTypeRepo;
import com.wushu.wushu.service.BaseReadServiceImpl;
import com.wushu.wushu.service.training.TrainingTypeService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TrainingTypeServiceImpl extends BaseReadServiceImpl<Integer, TrainingType, TrainingTypeDto, TrainingTypeRepo>
        implements TrainingTypeService {
    protected TrainingTypeServiceImpl(BaseEntityMapper<TrainingTypeDto, TrainingType> mapper, TrainingTypeRepo repo) {
        super(mapper, repo);
    }
}
