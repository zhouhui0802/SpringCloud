package com.zh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@EnableDiscoveryClient
public class borrowServiceApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(borrowServiceApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
