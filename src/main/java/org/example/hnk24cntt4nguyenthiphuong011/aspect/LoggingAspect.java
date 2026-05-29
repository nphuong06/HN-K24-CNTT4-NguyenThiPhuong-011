package org.example.hnk24cntt4nguyenthiphuong011.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.example.library.service.impl.BookServiceImpl.*(..))")
    public void logMethod(JoinPoint joinPoint) {

        log.info("Method Name: {}", joinPoint.getSignature().getName());

        Object[] args = joinPoint.getArgs();

        for (Object arg : args) {
            log.info("Data: {}", arg);
        }
    }
}