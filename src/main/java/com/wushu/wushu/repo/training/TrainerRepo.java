package com.wushu.wushu.repo.training;

import com.wushu.wushu.entity.training.Trainer;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepo extends BaseRepo<Trainer, Integer> {
}
