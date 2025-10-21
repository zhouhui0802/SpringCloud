package com.zh.service.client;

import com.zh.entity.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient(value = "userservice", fallback = UserFallbackClient.class)  // 声明为userservice的服务的http请求服务客户端
public interface UserClient {

    @RequestMapping("/user/{uid}")
    public User getUserByUid(@PathVariable("uid") int uid);
}
