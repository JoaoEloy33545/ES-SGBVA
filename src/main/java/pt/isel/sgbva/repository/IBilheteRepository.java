package pt.isel.sgbva.repository;

import java.util.Optional;
import pt.isel.sgbva.domain.Bilhete;

public interface IBilheteRepository {
    Optional<Bilhete> obterPorNumeroReservaEIdentificacao(String numReserva, String identificacao);
}
