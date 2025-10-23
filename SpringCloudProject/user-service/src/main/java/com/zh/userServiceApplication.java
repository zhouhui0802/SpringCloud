package com.zh;

import io.seata.spring.annotation.datasource.EnableAutoDataSourceProxy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@EnableAutoDataSourceProxy
public class userServiceApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(userServiceApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
