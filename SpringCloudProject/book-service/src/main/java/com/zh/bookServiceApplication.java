package com.zh;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

/**
 * Hello world!
 *
 */
@SpringBootApplication
// @MapperScan("com.zh.mapper")
@EnableDiscoveryClient
public class bookServiceApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(bookServiceApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
