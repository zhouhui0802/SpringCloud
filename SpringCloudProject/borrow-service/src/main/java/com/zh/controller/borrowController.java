package com.zh.controller;

import com.alibaba.fastjson.JSONObject;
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

/*    @RequestMapping("/borrow/{uid}")
    public userBorrowDetail borrow2(@PathVariable int uid) {
        return borrowservice.getUserBorrowDetailByUid(uid);
    }*/

    @RequestMapping("/borrow/take/{uid}/{bid}")
    JSONObject borrow(@PathVariable("uid") int uid, @PathVariable("bid") int bid) {
        borrowservice.doBorrow(uid,bid);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg","success");
        jsonObject.put("success",true);

        return jsonObject;
    }
}
