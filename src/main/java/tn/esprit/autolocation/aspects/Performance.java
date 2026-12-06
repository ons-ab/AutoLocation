package tn.esprit.autolocation.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component

public class Performance {

    @Around("execution(* tn.esprit.autolocation.services.ReservationServiceImpl.*(..))")
    public void performance (ProceedingJoinPoint pjp ) throws Throwable {
        long start = System.currentTimeMillis();
        pjp.proceed();
        long elapsedTime = System.currentTimeMillis() - start;
        System.out.println("Method execution time: " + elapsedTime + " milliseconds.");
    }
}
