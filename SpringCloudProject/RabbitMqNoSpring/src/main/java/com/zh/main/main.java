package com.zh.main;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;


public class main {
    public static void main(String[] args) {

        ConnectionFactory factory = new ConnectionFactory();

        //设定连接信息
        factory.setHost("localhost");
        factory.setPassword("5672");

        factory.setUsername("guest");
        factory.setPassword("guest");
        factory.setVirtualHost("/test");

        // 通过Connection创造新的Channel
        try(Connection connection = factory.newConnection();Channel channel = connection.createChannel()){
            //声明队列，如果队列不存在，会自动创建
            channel.queueDeclare("yyds",true,false,false,null);
            //将队列绑定到交换机
            channel.queueBind("yyds","amq.direct","my-yyds");
            //发布新的消息，转变为bytes[]
            channel.basicPublish("amq.direct","yyds",null,"Hello World".getBytes());

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
