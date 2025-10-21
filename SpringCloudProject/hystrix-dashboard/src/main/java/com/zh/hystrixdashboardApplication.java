package com.zh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.hystrix.dashboard.EnableHystrixDashboard;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@EnableHystrixDashboard
public class hystrixdashboardApplication
{
    public static void main( String[] args )
    {
        SpringApplication.run(hystrixdashboardApplication.class, args);
        System.out.println( "Hello World!" );
    }
}
