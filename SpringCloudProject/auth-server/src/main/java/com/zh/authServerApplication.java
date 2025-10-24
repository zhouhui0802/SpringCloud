package com.zh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@ComponentScan("com.zh.config")
public class authServerApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(authServerApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
