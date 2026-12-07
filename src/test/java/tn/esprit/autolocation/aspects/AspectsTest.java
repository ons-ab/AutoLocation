package tn.esprit.autolocation.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class AspectsTest {

    private JoinPoint creerJoinPoint(String nomMethode) {
        Signature signature = mock(Signature.class);
        when(signature.getName()).thenReturn(nomMethode);
        JoinPoint joinPoint = mock(JoinPoint.class);
        when(joinPoint.getSignature()).thenReturn(signature);
        return joinPoint;
    }

    @Test
    void logging_logMethodEntry_litLeNomDeLaMethode() {
        JoinPoint joinPoint = creerJoinPoint("ajouterReservation");

        new Logging().logMethodEntry(joinPoint);

        verify(joinPoint).getSignature();
    }

    @Test
    void logging_logMethodExit_litLeNomDeLaMethode() {
        JoinPoint joinPoint = creerJoinPoint("ajouterReservation");

        new Logging().logMethodExit(joinPoint);

        verify(joinPoint).getSignature();
    }

    @Test
    void logging_logMethodException_litLeNomDeLaMethode() {
        JoinPoint joinPoint = creerJoinPoint("ajouterReservation");

        new Logging().logMethodException(joinPoint);

        verify(joinPoint).getSignature();
    }

    @Test
    void performance_executeLaMethodeEtMesureLeTemps() throws Throwable {
        ProceedingJoinPoint pjp = mock(ProceedingJoinPoint.class);

        new Performance().performance(pjp);

        verify(pjp).proceed();
    }
}