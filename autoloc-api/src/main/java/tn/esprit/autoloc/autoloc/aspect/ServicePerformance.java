package tn.esprit.autoloc.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Logger;

@Aspect
@Component
public class ServicePerformance {

    private static final String SERVICES = "execution(public * tn.esprit.autoloc.autoloc.service..*(..))";

    private final Logger logger = Logger.getLogger(ServicePerformance.class.getName());
    private final ThreadLocal<Deque<Long>> debuts = ThreadLocal.withInitial(ArrayDeque::new);

    @Before(SERVICES)
    public void demarrerChrono() {
        debuts.get().push(System.nanoTime());
    }

    @After(SERVICES)
    public void arreterChrono(JoinPoint joinPoint) {
        Deque<Long> pile = debuts.get();
        long dureeMs = (System.nanoTime() - pile.pop()) / 1_000_000;
        logger.info(() -> joinPoint.getSignature().toShortString() + " exécuté en " + dureeMs + " ms");        if (pile.isEmpty()) {
            debuts.remove();
        }
    }
}