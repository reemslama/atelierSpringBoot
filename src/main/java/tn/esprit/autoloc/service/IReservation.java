package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Equipement;

import java.time.LocalDate;
import java.util.List;

public interface IReservation {
    Reservation addReservation(Reservation Reservation);
    Reservation updateReservation(Long id ,Reservation Reservation);
    void deleteReservation(Long id);
    Reservation getById(Long id);
    List<Reservation> findAll();
    List<Reservation> getResParDate(LocalDate date);
}
