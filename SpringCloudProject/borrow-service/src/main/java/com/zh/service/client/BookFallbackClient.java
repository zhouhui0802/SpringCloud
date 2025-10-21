package com.zh.service.client;

import com.zh.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookFallbackClient implements BookClient {

    @Override
    public Book findBookById(int bid) {
        Book book = new Book();
        book.setDesc("这是个Book的补救措施");
        return book;
    }
}
