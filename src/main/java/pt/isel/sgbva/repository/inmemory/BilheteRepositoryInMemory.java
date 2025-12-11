package pt.isel.sgbva.repository.inmemory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.Bilhete;
import pt.isel.sgbva.domain.Passageiro;
import pt.isel.sgbva.domain.Tarifa;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.repository.IBilheteRepository;

@Repository
public class BilheteRepositoryInMemory implements IBilheteRepository {

    private final Map<String, Bilhete> bilhetes = new HashMap<>();

    public BilheteRepositoryInMemory() {
        Voo voo = new Voo("TP123", "LIS", "MAD", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1), "ATIVO");
        Passageiro passageiro = new Passageiro(java.util.UUID.randomUUID(), "Ana Silva", LocalDate.of(1990, 5, 12), "ana@example.com", "912345678", "ABC12345");
        Tarifa tarifa = new Tarifa("T1", "Smart", java.math.BigDecimal.valueOf(120), "Alteração com taxa", "Sem reembolso", 10);
        Bilhete bilhete = new Bilhete("RES123", "ATIVO", LocalDateTime.now().minusDays(2), passageiro, voo, tarifa);
        bilhetes.put("RES123-ABC12345", bilhete);

        Voo vooCancelado = new Voo("TP456", "LIS", "PAR", LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(2).plusHours(2), "CANCELADO");
        Bilhete bilheteCancelado = new Bilhete("RES456", "ATIVO", LocalDateTime.now().minusDays(2), passageiro, vooCancelado, tarifa);
        bilhetes.put("RES456-ABC12345", bilheteCancelado);

        // Bilhetes para os voos SGB (testes de check-in)
        Passageiro joao = new Passageiro(java.util.UUID.randomUUID(), "João Santos", LocalDate.of(1985, 3, 15), "joao@example.com", "963852741", "123456789");
        Passageiro maria = new Passageiro(java.util.UUID.randomUUID(), "Maria Costa", LocalDate.of(1992, 7, 20), "maria@example.com", "925814736", "987654321");
        Passageiro pedro = new Passageiro(java.util.UUID.randomUUID(), "Pedro Oliveira", LocalDate.of(1988, 11, 8), "pedro@example.com", "914725836", "111222333");

        Voo sgb001 = new Voo("SGB001", "LIS", "OPO", LocalDateTime.of(2025, 12, 12, 8, 30), LocalDateTime.of(2025, 12, 12, 9, 25), "ATIVO");
        Voo sgb002 = new Voo("SGB002", "LIS", "OPO", LocalDateTime.of(2025, 12, 12, 18, 15), LocalDateTime.of(2025, 12, 12, 19, 10), "ATIVO");
        Voo sgb003 = new Voo("SGB003", "LIS", "MAD", LocalDateTime.of(2025, 12, 13, 7, 45), LocalDateTime.of(2025, 12, 13, 9, 0), "ATIVO");

        Bilhete bilhete001 = new Bilhete("RES001", "ATIVO", LocalDateTime.now().minusDays(5), joao, sgb001, tarifa);
        bilhetes.put("RES001-123456789", bilhete001);

        Bilhete bilhete002 = new Bilhete("RES002", "ATIVO", LocalDateTime.now().minusDays(5), maria, sgb002, tarifa);
        bilhetes.put("RES002-987654321", bilhete002);

        Bilhete bilhete003 = new Bilhete("RES003", "ATIVO", LocalDateTime.now().minusDays(5), pedro, sgb003, tarifa);
        bilhetes.put("RES003-111222333", bilhete003);
    }

    @Override
    public Optional<Bilhete> obterPorNumeroReservaEIdentificacao(String numReserva, String identificacao) {
        return Optional.ofNullable(bilhetes.get(numReserva + "-" + identificacao));
    }
}
