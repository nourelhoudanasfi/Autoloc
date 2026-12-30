package tn.esprit.autoloc.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private final Logger logger = Logger.getLogger(RepositoryLogging.class.getName());

    @Before("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void logDebut(JoinPoint joinPoint) {
        logger.info(() -> "Début de l'exécution : " + nom(joinPoint));
    }

    @After("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void logFin(JoinPoint joinPoint) {
        logger.info(() -> "Fin de l'exécution : " + nom(joinPoint));
    }

    private String nom(JoinPoint joinPoint) {
        return joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
    }
}