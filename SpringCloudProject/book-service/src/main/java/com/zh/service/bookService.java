package com.zh.service;

import com.zh.entity.Book;

public interface bookService {

    Book getBookById(int bid);

    int getRemain(int bid);

    boolean setRemain(int bid, int count);
}
