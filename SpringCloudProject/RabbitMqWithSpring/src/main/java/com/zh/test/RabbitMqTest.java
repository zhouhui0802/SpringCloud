package com.zh.test;

import com.zh.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class RabbitMqTest {

    @Resource
    RabbitTemplate rabbitTemplate;

    @Test
    public void publisher(){
        //使用该方法直接一步到位
        Object res=rabbitTemplate.convertSendAndReceive("amq.direct","my-yyds",new User());
        System.out.println(res);
    }
}
