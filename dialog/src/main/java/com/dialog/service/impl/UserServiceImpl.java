package com.dialog.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dialog.mapper.UserMapper;
import com.dialog.entity.User;
import com.dialog.service.IUserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
}\n