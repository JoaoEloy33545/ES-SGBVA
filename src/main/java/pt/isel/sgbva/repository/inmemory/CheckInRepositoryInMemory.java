package pt.isel.sgbva.repository.inmemory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.Bilhete;
import pt.isel.sgbva.domain.CheckIn;
import pt.isel.sgbva.domain.Lugar;
import pt.isel.sgbva.repository.ICheckInRepository;

@Repository
public class CheckInRepositoryInMemory implements ICheckInRepository {

    private final List<CheckIn> checkins = new ArrayList<>();

    @Override
    public CheckIn registarCheckIn(Bilhete bilhete, Lugar lugar) {
        CheckIn checkIn = new CheckIn(UUID.randomUUID(), LocalDateTime.now(), "MOBILE", bilhete.getVoo().getPartidaUTC().minusHours(36), bilhete.getVoo().getPartidaUTC().minusHours(1), bilhete, lugar);
        checkins.add(checkIn);
        return checkIn;
    }
}
