package tn.esprit.tic.ssa.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* tn.esprit.tic.ssa.autoloc.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("[LOGGING] Appel de la méthode : {} | Paramètres : {}",
                methodName, Arrays.toString(args));
    }

    @After("execution(* tn.esprit.tic.ssa.autoloc.service.*.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        log.info("[LOGGING] Fin d'exécution de la méthode : {}",
                joinPoint.getSignature().getName());
    }
}