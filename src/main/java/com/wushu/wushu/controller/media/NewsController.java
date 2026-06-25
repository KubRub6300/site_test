package com.wushu.wushu.controller.media;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.common.UserDto;
import com.wushu.wushu.dto.media.NewsDto;
import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.entity.media.News;
import com.wushu.wushu.service.common.UserService;
import com.wushu.wushu.service.media.NewsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/news")
public class NewsController extends BaseController<Integer, News, NewsDto, NewsService> {

    public NewsController(NewsService service) {
        super(service);
    }
}
