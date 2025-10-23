package com.zh.service;

import com.zh.entity.User;

public interface userService {

    User getUserById(int uid);

    int getRemain(int uid);

    boolean setRemain(int uid, int remain);
}
