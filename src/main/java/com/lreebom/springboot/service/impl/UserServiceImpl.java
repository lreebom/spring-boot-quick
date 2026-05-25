package com.lreebom.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lreebom.springboot.entity.User;
import com.lreebom.springboot.mapper.UserMapper;
import com.lreebom.springboot.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
