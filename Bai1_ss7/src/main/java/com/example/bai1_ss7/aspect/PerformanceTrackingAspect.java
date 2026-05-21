package com.example.bai1_ss7.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceTrackingAspect {

    @Around("execution(* com.example.bai1_ss7.Service.*.*(..))")
    public Object trackExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        String methodName = joinPoint.getSignature().toShortString();

        System.out.println(
                "PERFORMANCE LOG: " +
                        methodName +
                        " chạy trong " +
                        (endTime - startTime) +
                        "ms"
        );

        return result;
    }
}