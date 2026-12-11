package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class RepositoryLogging {

    @Before("execution(public * tn.esprit.autoloc.repository.*.*(..))")
    public void debut(JoinPoint joinPoint) {
        log.info("Début de {}.{}", joinPoint.getSignature().getDeclaringType().getSimpleName(),
                joinPoint.getSignature().getName());
    }

    @After("execution(public * tn.esprit.autoloc.repository.*.*(..))")
    public void fin(JoinPoint joinPoint) {
        log.info("Fin de {}.{}", joinPoint.getSignature().getDeclaringType().getSimpleName(),
                joinPoint.getSignature().getName());
    }
}
