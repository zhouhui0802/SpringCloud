package com.zh.controller;

import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import com.zh.entity.userBorrowDetail;
import com.zh.service.borrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
public class borrowController {

    @Autowired
    borrowService borrowservice;

    @HystrixCommand(fallbackMethod = "onError")
    @RequestMapping("/borrow/{uid}")
    public userBorrowDetail borrow(@PathVariable int uid) {
        return borrowservice.getUserBorrowDetailByUid(uid);
    }

    //假设服务上一层断了  参数跟上面的方法保持一致
    userBorrowDetail onError(int uid){
        System.out.println("执行补救措施");
        return new userBorrowDetail(null, Collections.emptyList());
    }
}
