package com.zh.listener;

import com.zh.entity.User;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TestListener {

    @RabbitListener(queues = "yyds",messageConverter = "jacksonConverter")
    public void receive(User message) {
        System.out.println(message);
    }
}
