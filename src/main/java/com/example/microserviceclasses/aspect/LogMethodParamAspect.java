package com.example.microserviceclasses.aspect;

import com.example.microserviceclasses.annotation.LogMethodParam;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LogMethodParamAspect {

    @Before("@annotation(logMethodParam)")
    public void logParams(JoinPoint joinPoint, LogMethodParam logMethodParam) {
        System.out.println("[@LogMethodParam] Method: " + joinPoint.getSignature().toShortString()
                + " | Params: " + Arrays.toString(joinPoint.getArgs()));
    }
}
