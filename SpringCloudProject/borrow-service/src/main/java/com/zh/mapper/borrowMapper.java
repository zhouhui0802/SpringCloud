package com.zh.mapper;

import com.zh.entity.Borrow;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface borrowMapper {

    @Select("select * from db_borrow where uid=#{uid}")
    List<Borrow> getBorrowByUid(int uid);

    @Select("select * from db_borrow where bid=#{bid}")
    List<Borrow> getBorrowByBid(int bid);

    @Select("select * from db_borrow where uid=#{uid} and bid=#{bid}")
    List<Borrow> getBorrow(int uid,int bid);

    @Insert("insert into db_borrow(uid,bid) values(#{uid},#{bid})")
    int addBorrow(int uid,int bid);
}
