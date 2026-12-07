package tn.esprit.autoloc.repository;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public interface IReservationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findByClientEmail(String email);

    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :date")
    List<Reservation> afficherLesReservationsParDate(LocalDate date);
}
