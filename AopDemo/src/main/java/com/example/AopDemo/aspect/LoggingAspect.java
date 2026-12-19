package com.example.AopDemo.aspect;

import com.example.AopDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(String com.example.AopDemo.service.StudentService.createStudent())")
//    public void logBeforeMethod(JoinPoint joinPoint) {
//
//        Object[] arr = joinPoint.getArgs();
//
//        System.out.println("Student is going to be saved");
//
////        boolean allowed = false;
////
////        if (!allowed) {
////            throw new RuntimeException("Method Execution not allowed");
////        }
//
//    }

    @AfterReturning(
            value = "execution" + "(*" + " com.example.AopDemo.service.StudentService"
                    + ".createStudent(..))",
            returning = "result")
    public void logAfterReturningMethod(Student result) {
//        System.out.println("logAfterReturningMethod called");
        result.setName("Shubham");
        result.setAge(22);

        System.out.println("Intercepted createStudent()");
    }
}
