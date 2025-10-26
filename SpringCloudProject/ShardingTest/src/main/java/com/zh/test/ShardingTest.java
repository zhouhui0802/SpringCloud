package com.zh.test;

import com.zh.entity.User;
import com.zh.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class ShardingTest {

    @Resource
    UserMapper userMapper;

    @Test
    void contextLoads() {
        for(int i=0;i<10;i++){
            userMapper.addUser(new User(i,"xxx","ccc"));
        }
    }
}
