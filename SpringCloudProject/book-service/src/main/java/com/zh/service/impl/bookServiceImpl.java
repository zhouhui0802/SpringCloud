package com.zh.service.impl;

import com.zh.entity.Book;
import com.zh.mapper.bookMapper;
import com.zh.service.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class bookServiceImpl implements bookService {

    @Resource
    bookMapper bm;


    @Override
    public Book getBookById(int bid) {
        return bm.getBookById(bid);
    }

    @Override
    public int getRemain(int bid) {
        return bm.getRemain(bid);
    }

    @Override
    public boolean setRemain(int bid, int count) {
        return bm.setRemain(bid,count)>0;
    }
}
