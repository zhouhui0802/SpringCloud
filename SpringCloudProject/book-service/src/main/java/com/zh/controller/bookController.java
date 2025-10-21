package com.zh.controller;

import com.zh.entity.Book;
import com.zh.service.bookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController

public class bookController {

    @Resource
    bookService bookservice;

    @RequestMapping("/book/{bid}")
    public Book findBookById(@PathVariable("bid") int bid, HttpServletRequest request){

        System.out.println(request.getHeader("Test"));
        return bookservice.getBookById(bid);
    }
}
