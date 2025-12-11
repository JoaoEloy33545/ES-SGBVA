package pt.isel.sgbva.repository;

import pt.isel.sgbva.domain.Bilhete;
import pt.isel.sgbva.domain.CheckIn;
import pt.isel.sgbva.domain.Lugar;

public interface ICheckInRepository {
    CheckIn registarCheckIn(Bilhete bilhete, Lugar lugar);
}
