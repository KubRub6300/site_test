package com.wushu.wushu.service.common.impl;

import com.wushu.wushu.dto.common.UserDto;
import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.mapper.BaseEntityMapper;
import com.wushu.wushu.repo.common.UserRepo;
import com.wushu.wushu.service.BaseServiceImpl;
import com.wushu.wushu.service.common.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserServiceImpl extends BaseServiceImpl<Integer, User, UserDto, UserRepo> implements UserService {
    protected UserServiceImpl(BaseEntityMapper<UserDto, User> mapper, UserRepo repo) {
        super(mapper, repo);
    }
}
