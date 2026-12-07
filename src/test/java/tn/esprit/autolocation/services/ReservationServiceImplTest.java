package tn.esprit.autolocation.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autolocation.entities.Reservation;
import tn.esprit.autolocation.entities.StatutReservation;
import tn.esprit.autolocation.entities.Vehicule;
import tn.esprit.autolocation.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private ReservationRepository rrep;

    @InjectMocks
    private ReservationServiceImpl service;

    private Reservation creerReservation(Long id, LocalDate debut) {
        Reservation r = new Reservation();
        r.setIdReservation(id);
        r.setDateDebut(debut);
        r.setDateFin(debut != null ? debut.plusDays(3) : null);
        r.setStatut(StatutReservation.TERMINEE);
        return r;
    }

    @Test
    void ajouterReservation_avecDateDebut_retourneLaReservation() {
        Reservation r = creerReservation(1L, LocalDate.of(2026, 12, 1));
        when(rrep.save(r)).thenReturn(r);

        Reservation resultat = service.ajouterReservation(r);

        assertEquals(1L, resultat.getIdReservation());
        verify(rrep).save(r);
    }

    @Test
    void ajouterReservation_sansDateDebut_leveUneException() {
        Reservation r = creerReservation(2L, null);
        when(rrep.save(r)).thenReturn(r);

        assertThrows(RuntimeException.class, () -> service.ajouterReservation(r));
    }

    @Test
    void supprimerReservation_appelleDeleteById() {
        service.supprimerReservation(5L);

        verify(rrep).deleteById(5L);
    }

    @Test
    void modifierReservation_sauvegardeLaReservation() {
        Reservation r = creerReservation(3L, LocalDate.of(2026, 12, 5));
        when(rrep.save(r)).thenReturn(r);

        Reservation resultat = service.modfierReservation(r);

        assertSame(r, resultat);
    }

    @Test
    void afficherListe_retourneToutesLesReservations() {
        when(rrep.findAll()).thenReturn(List.of(
                creerReservation(1L, LocalDate.now()),
                creerReservation(2L, LocalDate.now())));

        assertEquals(2, service.afficherListe().size());
    }

    @Test
    void reservationParId_existante_retourneLaReservation() {
        Reservation r = creerReservation(1L, LocalDate.now());
        when(rrep.findById(1L)).thenReturn(Optional.of(r));

        assertEquals(1L, service.reservationParId(1L).getIdReservation());
    }

    @Test
    void reservationParId_inexistante_retourneNull() {
        when(rrep.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.reservationParId(99L));
    }

    @Test
    void ajouterListe_sauvegardeToutesLesReservations() {
        List<Reservation> liste = List.of(
                creerReservation(1L, LocalDate.now()),
                creerReservation(2L, LocalDate.now()));
        when(rrep.saveAll(liste)).thenReturn(liste);

        assertEquals(2, service.ajouterListe(liste).size());
    }

    @Test
    void selectRByDB_retourneLesReservationsApresLaDate() {
        LocalDate date = LocalDate.of(2026, 1, 1);
        when(rrep.findByDateDebutGreaterThan(date))
                .thenReturn(List.of(creerReservation(1L, date.plusDays(1))));

        assertEquals(1, service.selectRByDB(date).size());
    }

    @Test
    void selectByFinEtStatut_retourneLesReservationsFiltrees() {
        LocalDate debut = LocalDate.of(2026, 1, 1);
        LocalDate fin = LocalDate.of(2026, 12, 31);
        when(rrep.findAllByDateFinBetweenAndStatut(debut, fin, StatutReservation.TERMINEE))
                .thenReturn(List.of(creerReservation(1L, debut)));

        assertEquals(1, service.selectByFinEtStatut(debut, fin, StatutReservation.TERMINEE).size());
    }

    @Test
    void getModeles_parcourtLesReservationsTerminees() {
        Vehicule v = new Vehicule();
        v.setModele("Clio");
        Reservation r = creerReservation(1L, LocalDate.now());
        r.setVehicule(v);
        when(rrep.findByStatut(StatutReservation.TERMINEE)).thenReturn(List.of(r));

        service.getModeles();

        verify(rrep).findByStatut(StatutReservation.TERMINEE);
    }
}