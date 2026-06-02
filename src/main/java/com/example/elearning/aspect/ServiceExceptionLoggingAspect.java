package com.example.elearning.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.elearning.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        String className = joinPoint.getSignature()
                .getDeclaringType()
                .getSimpleName();

        String methodName = joinPoint.getSignature().getName();

        System.out.println(
                "[SECURE SERVICE LOG] Class: " + className
                        + ", Method: " + methodName
                        + ", Exception: " + ex.getClass().getSimpleName()
                        + ", Message: " + ex.getMessage()
        );
    }
}