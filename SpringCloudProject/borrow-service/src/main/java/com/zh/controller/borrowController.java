package com.zh.controller;

import com.zh.entity.userBorrowDetail;
import com.zh.service.borrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class borrowController {

    @Autowired
    borrowService borrowservice;

    @RequestMapping("/borrow/{uid}")
    public userBorrowDetail borrow(@PathVariable int uid) {
        return borrowservice.getUserBorrowDetailByUid(uid);
    }
}
