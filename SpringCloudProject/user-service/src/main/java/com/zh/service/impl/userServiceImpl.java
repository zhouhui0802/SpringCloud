package com.zh.service.impl;

import com.zh.entity.User;
import com.zh.mapper.userMapper;
import com.zh.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class userServiceImpl implements userService {

    @Autowired
    userMapper um;

    @Override
    public User getUserById(int uid) {
        return um.getUserById(uid);
    }

    @Override
    public int getRemain(int uid) {
        return um.getUserBookRemain(uid);
    }

    @Override
    public boolean setRemain(int uid, int remain) {
        return um.updateBookCount(uid,remain)>0;
    }
}
