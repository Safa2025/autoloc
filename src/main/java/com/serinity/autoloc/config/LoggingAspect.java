package com.serinity.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.serinity.autoloc.services..*(..))")
    public void before(JoinPoint jp) {
        log.info("Appel de la methode : {} avec parametres : {}",
                jp.getSignature().getName(), Arrays.toString(jp.getArgs()));
    }

    @After("execution(* com.serinity.autoloc.services..*(..))")
    public void after(JoinPoint jp) {
        log.info("Fin d'execution de la methode : {}", jp.getSignature().getName());
    }
}
