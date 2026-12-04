package com.serinity.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {
    private static final Logger log = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.serinity.autoloc.services..*(..))", throwing = "ex")
    public void onException(JoinPoint jp, Exception ex) {
        log.error("Exception dans la methode : {} | Type : {} | Message : {}",
                jp.getSignature().getName(), ex.getClass().getName(), ex.getMessage());
    }
}
