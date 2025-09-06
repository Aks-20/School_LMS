package com.ncu.School_Lms.course;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan(basePackages = "com.ncu.School_Lms.course")
public class CourseServiceApplication 
{
    public static void main(String[] args) 
    {
        SpringApplication.run(CourseServiceApplication.class, args);
    }
}