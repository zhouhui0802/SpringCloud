package com.zh.service;

import com.zh.entity.userBorrowDetail;

public interface borrowService {

    userBorrowDetail getUserBorrowDetailByUid(int uid);

    boolean doBorrow(int uid,int bid);
}
