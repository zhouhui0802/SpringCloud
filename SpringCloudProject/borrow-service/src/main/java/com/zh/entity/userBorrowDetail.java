package com.zh.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import com.zh.entity.User;
import com.zh.entity.Book;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class userBorrowDetail {

    User user;

    List<Book> bookList;

}
