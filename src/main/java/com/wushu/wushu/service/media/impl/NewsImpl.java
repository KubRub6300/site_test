package com.wushu.wushu.service.media.impl;

import com.wushu.wushu.dto.media.NewsDto;
import com.wushu.wushu.entity.media.News;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.media.NewsRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.media.NewsService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class NewsImpl extends BaseServiceImpl<Integer, News, NewsDto, NewsRepo> implements NewsService {
    protected NewsImpl(BaseEntityMapper<NewsDto, News> mapper, NewsRepo repo) {
        super(mapper, repo);
    }
}
