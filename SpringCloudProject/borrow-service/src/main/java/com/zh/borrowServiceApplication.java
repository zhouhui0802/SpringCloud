package com.zh;

import io.seata.spring.annotation.datasource.EnableAutoDataSourceProxy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@EnableAutoDataSourceProxy
public class borrowServiceApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(borrowServiceApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
