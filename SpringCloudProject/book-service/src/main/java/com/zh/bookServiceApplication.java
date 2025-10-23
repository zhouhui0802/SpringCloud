package com.zh;

import io.seata.spring.annotation.datasource.EnableAutoDataSourceProxy;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Hello world!
 *
 */
@SpringBootApplication
// @MapperScan("com.zh.mapper")
@EnableAutoDataSourceProxy
public class bookServiceApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(bookServiceApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
