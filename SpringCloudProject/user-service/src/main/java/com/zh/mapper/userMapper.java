package com.zh.mapper;

import com.zh.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface userMapper {

    @Select("select * from db_user where uid=#{uid}")
    User getUserById(int uid);
}
