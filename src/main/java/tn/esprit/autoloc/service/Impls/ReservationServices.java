package tn.esprit.autoloc.service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.service.IReservation;

import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservation {
    private final IReservationRepository iReservationRepository;// bel final
    @Override
    public Reservation addReservation(Reservation Reservation) {
        return iReservationRepository.save(Reservation);
    }

    @Override
    public Reservation updateReservation(Long id ,Reservation Reservation) {
        return iReservationRepository.save(Reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        iReservationRepository.deleteById(id);
    }

    @Override
    public Reservation getById(Long id) { //type de retour c pas un objet donc on va le convertir
        return iReservationRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Reservation not found"));
    }

    @Override
    public List<Reservation> findAll() {
        return iReservationRepository.findAll();
    }

    @Override
    public List<Reservation> getResParDate(LocalDate date) {
        return  iReservationRepository.afficherLesReservationsParDate(date);
    }
}
