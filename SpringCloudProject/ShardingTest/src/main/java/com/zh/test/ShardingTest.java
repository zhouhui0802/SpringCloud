package com.zh.test;

import com.zh.ShardingTestApplication;
import com.zh.entity.User;
import com.zh.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class ShardingTest {

    @Resource
    UserMapper userMapper;

//    @Test
//    void contextLoads() {
//        for(int i=30;i<40;i++){
//            userMapper.addUser(new User(i,"xxx","ccc"));
//        }
//    }

    @Test
    void contextLoads1() {
        for(int i=10;i<20;i++){
            userMapper.addUser(new User("xxx","ccc"));
        }
    }
}
