package com.smartcampus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartcampus.entity.User;

public interface IUserService extends IService<User> {
    String login(String username, String password);
}
