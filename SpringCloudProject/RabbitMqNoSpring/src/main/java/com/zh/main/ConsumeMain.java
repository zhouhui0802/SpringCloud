package com.zh.main;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class ConsumeMain {
    public static void main(String[] args) throws Exception{
        ConnectionFactory factory = new ConnectionFactory();

        //设定连接信息
        factory.setHost("localhost");
        factory.setPassword("5672");

        factory.setUsername("guest");
        factory.setPassword("guest");
        factory.setVirtualHost("/test");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.basicConsume("yyds",false,(s, delivery) -> {
            System.out.println(new String(delivery.getBody()));

            channel.basicAck(delivery.getEnvelope().getDeliveryTag(),false);
        },s->{});
    }
}
