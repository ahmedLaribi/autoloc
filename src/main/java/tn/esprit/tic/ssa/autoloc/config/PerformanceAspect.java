package tn.esprit.tic.ssa.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.tic.ssa.autoloc.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();   // exécute la vraie méthode

        long duration = System.currentTimeMillis() - start;
        String methodName = joinPoint.getSignature().getName();

        log.info("[PERFORMANCE] Méthode {} exécutée en {} ms", methodName, duration);
        if (duration > 1000) {
            log.warn("[PERFORMANCE] ATTENTION : la méthode {} est lente ({} ms > 1000 ms)",
                    methodName, duration);
        }
        return result;   // indispensable : on retourne le résultat
    }
}