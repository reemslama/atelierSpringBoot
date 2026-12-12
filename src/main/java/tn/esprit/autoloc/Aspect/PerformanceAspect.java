package tn.esprit.autoloc.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autoloc.*service..*(..))")
    public Object mesurerPerformance(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long debut = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long fin = System.currentTimeMillis();

            long duree = fin - debut;

            log.info("La methode {}() a pris {} ms",
                    joinPoint.getSignature().getName(),
                    duree);

            if (duree > 1000) {
                log.warn("Methode lente : {}() - {} ms",
                        joinPoint.getSignature().getName(),
                        duree);
            }
        }
    }
}