package com.zh.controller;

import com.zh.entity.User;
import com.zh.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope  // 允许对Nacos的配置进行热访问
public class userController {

    @Autowired
    userService us;

    @Value("${test.name}")
    String name;

    @RequestMapping("/user/{uid}")
    public User getUserByUid(@PathVariable("uid") int uid) {
        System.out.println("UserController被调用了");
        System.out.println(name);
        return us.getUserById(uid);
    }
}
