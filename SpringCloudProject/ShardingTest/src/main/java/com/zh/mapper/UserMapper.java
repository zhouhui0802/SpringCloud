package com.zh.mapper;

import com.zh.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from db_user where id=#{id}")
    User getUserById(int id);

    @Insert("insert into db_user(id,name,passwd) values(#{id},#{name},#{passwd})")
    int addUser(User user);
}
