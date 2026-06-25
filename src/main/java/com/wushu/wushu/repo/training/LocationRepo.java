package com.wushu.wushu.repo.training;

import com.wushu.wushu.entity.training.Location;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationRepo extends BaseRepo<Location, Integer> {
}
