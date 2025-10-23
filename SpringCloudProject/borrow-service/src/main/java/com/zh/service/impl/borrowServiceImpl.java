package com.zh.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.zh.entity.Book;
import com.zh.entity.Borrow;
import com.zh.entity.User;
import com.zh.entity.userBorrowDetail;
import com.zh.mapper.borrowMapper;
import com.zh.service.borrowService;
import com.zh.service.client.BookClient;
import com.zh.service.client.UserClient;
import io.seata.spring.annotation.GlobalTransactional;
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
    //@SentinelResource("getBorrow")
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

    @GlobalTransactional
    @Override
    public boolean doBorrow(int uid, int bid) {
        // 判断图书和用户是否都支持借阅
        if(bookClient.bookRemain(bid)<1){
            throw new RuntimeException("图书数量不足");
        }
        if(userClient.userRemain(uid)<1){
            throw new RuntimeException("用户借阅数量不足");
        }

        if(!bookClient.bookBorrow(bid)){
            throw new RuntimeException("借阅图书时出现错误");
        }

        if(bm.getBorrow(uid,bid)!=null){
            throw new RuntimeException("此书籍已经被此用户借阅了");
        }

        if(bm.addBorrow(uid,bid)<=0){
            throw new RuntimeException("在录入图书系统的时候出现错误");
        }

        if(!userClient.userBorrow(uid)){
            throw new RuntimeException("在借阅的时候出现错误");
        }

        return true;
    }
}
