package com.wushu.wushu.controller.common;

import com.wushu.wushu.controller.BaseController;
import com.wushu.wushu.dto.common.UserDto;
import com.wushu.wushu.entity.common.User;
import com.wushu.wushu.service.common.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController extends BaseController<Integer, User, UserDto, UserService> {

    public UserController(UserService service) {
        super(service);
    }
}
