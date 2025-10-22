package com.zh.controller;

import com.zh.entity.User;
import com.zh.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userController {

    @Autowired
    userService us;

    @RequestMapping("/user/{uid}")
    public User getUserByUid(@PathVariable("uid") int uid) {
        System.out.println("UserController被调用了");
        return us.getUserById(uid);
    }
}
