package com.zh.service.client;

import com.zh.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserFallbackClient implements UserClient {


    @Override
    public User getUserByUid(int uid) {
        User user = new User();
        user.setName("我是User的补救措施");
        return user;
    }
}
