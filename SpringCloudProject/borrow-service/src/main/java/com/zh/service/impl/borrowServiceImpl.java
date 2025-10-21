package com.zh.service.impl;

import com.zh.entity.Book;
import com.zh.entity.Borrow;
import com.zh.entity.User;
import com.zh.entity.userBorrowDetail;
import com.zh.mapper.borrowMapper;
import com.zh.service.borrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class borrowServiceImpl implements borrowService {

    @Autowired
    borrowMapper bm;

    @Override
    public userBorrowDetail getUserBorrowDetailByUid(int uid) {
        List<Borrow> borrowList=bm.getBorrowByUid(uid);

        //通过RestTemplate支持多种方式的远程调用
        RestTemplate restTemplate=new RestTemplate();

        User user=restTemplate.getForObject("http://localhost:8301/user/"+uid, User.class);

        List<Book> bookList = borrowList.stream()
                .map(b->restTemplate.getForObject("http://localhost:8101/book/"+b.getBid(), Book.class))
                .collect(Collectors.toList());
        return new userBorrowDetail(user,bookList);
    }
}
