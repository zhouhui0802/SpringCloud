package com.zh.config;


import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfiguration {

    @Bean("directExchange")
    public Exchange exchange() {  // 定义交换机Bean 可以很多个
        return ExchangeBuilder.directExchange("amq.direct").build();
    }

    @Bean("yydsQueue")
    public Queue queue() {  // 定义消息队列
        return QueueBuilder.
                durable("yyds").build();  // 非持久化类型
    }

    @Bean("binding")
    public Binding binding(@Qualifier("directExchange") Exchange exchange,
                           @Qualifier("yydsQueue") Queue queue) {
        return BindingBuilder.bind(queue) // 绑定队列
                .to(exchange) // 到交换机
                .with("my-yyds")  //使用自定义的routingKey
                .noargs();
    }

    @Bean("jacksonConverter")
    public Jackson2JsonMessageConverter converter(){  // 直接创建一个用于json转bean
        return new Jackson2JsonMessageConverter();
    }
}
