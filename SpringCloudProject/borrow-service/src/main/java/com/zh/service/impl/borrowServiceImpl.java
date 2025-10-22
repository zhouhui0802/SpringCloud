package com.zh.service.impl;

import com.zh.entity.Book;
import com.zh.entity.Borrow;
import com.zh.entity.User;
import com.zh.entity.userBorrowDetail;
import com.zh.mapper.borrowMapper;
import com.zh.service.borrowService;
import com.zh.service.client.BookClient;
import com.zh.service.client.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class borrowServiceImpl implements borrowService {

    @Autowired
    borrowMapper bm;

    @Resource
    UserClient userClient;

    @Resource
    BookClient bookClient;


    @Override
    public userBorrowDetail getUserBorrowDetailByUid(int uid) {
        List<Borrow> borrowList=bm.getBorrowByUid(uid);

        //通过RestTemplate支持多种方式的远程调用
        //RestTemplate restTemplate=new RestTemplate();

        User user=userClient.getUserById(uid);

        List<Book> bookList = borrowList.stream()
                .map(b->bookClient.getBookById(b.getBid()))
                .collect(Collectors.toList());
        return new userBorrowDetail(user,bookList);
    }
}
