package tn.esprit.autoloc.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
//sepration entre metier et services
public class LoggingAspect {

    @Pointcut("execution(* tn.esprit.autoloc.*service..*(..))")
    public void coucheService() {
    }
    //s'exécute avantla méthode
    @Before("coucheService()")
    public void LogEntree(JoinPoint joinPoint) {
        log.info(">> Appel de {}() avec arguments = {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }
    // s'exécute après la méthode
    @After("coucheService()")
    public void LogSortie(JoinPoint joinPoint) {
        log.info("<< Fin de la méthode {}()",
                joinPoint.getSignature().getName());
    }
}