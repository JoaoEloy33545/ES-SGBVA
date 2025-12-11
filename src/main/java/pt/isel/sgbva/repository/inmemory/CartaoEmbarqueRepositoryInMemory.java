package pt.isel.sgbva.repository.inmemory;

import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.CartaoEmbarque;
import pt.isel.sgbva.domain.CheckIn;
import pt.isel.sgbva.repository.ICartaoEmbarqueRepository;

@Repository
public class CartaoEmbarqueRepositoryInMemory implements ICartaoEmbarqueRepository {
    @Override
    public CartaoEmbarque gerarCartao(CheckIn checkIn) {
        return new CartaoEmbarque(
            UUID.randomUUID(),
            "QR-" + checkIn.getId(),
            "A",
            checkIn.getBilhete().getVoo().getPartidaUTC().minusMinutes(40),
            checkIn
        );
    }
}
