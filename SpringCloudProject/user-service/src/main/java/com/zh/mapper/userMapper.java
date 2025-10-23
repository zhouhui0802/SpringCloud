package com.zh.mapper;

import com.zh.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface userMapper {

    @Select("select * from db_user where uid=#{uid}")
    User getUserById(int uid);

    @Select("select book_count from db_user where uid=#{uid}")
    int getUserBookRemain(int uid);

    @Update("update db_user set book_count= #{count} where uid=#{uid}")
    int updateBookCount(int uid, int count);
}
