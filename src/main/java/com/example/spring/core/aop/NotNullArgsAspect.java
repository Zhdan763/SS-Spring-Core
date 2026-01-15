package com.example.spring.core.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class NotNullArgsAspect {

    @Around("@annotation(notNullArgs)")
    public Object check(
            ProceedingJoinPoint proceedingJoinPoint,
            NotNullArgs notNullArgs
    ) throws Throwable {
        Object[] a = proceedingJoinPoint.getArgs();

        for (int i = 0; i < a.length; i++) {
            if (a[i] == null) {
                String method = proceedingJoinPoint.getSignature().getName();
                throw new IllegalArgumentException(method + " arg[" + i + "] is null");
            }

        }
        return proceedingJoinPoint.proceed();
    }

}
