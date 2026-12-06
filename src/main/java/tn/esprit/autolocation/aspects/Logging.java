package tn.esprit.autolocation.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {
    @Before("execution(* tn.esprit.autolocation.services.ReservationServiceImpl.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed : " + name );
    }


    @After("execution(* tn.esprit.autolocation.services.ReservationServiceImpl.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method finished : " + name);
    }


    @AfterThrowing("execution(* tn.esprit.autolocation.services.ReservationServiceImpl.*(..))")
    public void logMethodException(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed with errors : " + name);
    }

}


