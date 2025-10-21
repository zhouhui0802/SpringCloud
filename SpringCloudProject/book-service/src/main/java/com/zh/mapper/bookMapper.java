package com.zh.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.zh.entity.Book;

@Mapper
public interface bookMapper {

    @Select("select * from db_book where bid=#{bid}")
    Book getBookById(int bid);
}
