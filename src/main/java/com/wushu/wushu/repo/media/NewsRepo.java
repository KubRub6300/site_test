package com.wushu.wushu.repo.media;

import com.wushu.wushu.entity.media.News;
import com.wushu.wushu.repo.BaseRepo;
import org.springframework.stereotype.Repository;

@Repository
public interface NewsRepo extends BaseRepo<News, Integer> {
}