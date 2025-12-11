package pt.isel.sgbva.repository.inmemory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;
import pt.isel.sgbva.repository.IVooRepository;

@Repository
public class VooRepositoryInMemory implements IVooRepository {

    private final List<Voo> voos = new ArrayList<>();

    public VooRepositoryInMemory() {
        voos.add(new Voo("TP123", "LIS", "MAD", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(1), "ATIVO"));
        voos.add(new Voo("TP456", "LIS", "PAR", LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(2).plusHours(2), "CANCELADO"));

        // Exemplos fixos para testes manuais - voos com datas futuras dentro da janela de check-in
        voos.add(new Voo(
            "SGB001",
            "LIS",
            "OPO",
            LocalDateTime.of(2025, 12, 12, 8, 30),
            LocalDateTime.of(2025, 12, 12, 9, 25),
            "ATIVO"
        ));
        voos.add(new Voo(
            "SGB002",
            "LIS",
            "OPO",
            LocalDateTime.of(2025, 12, 12, 18, 15),
            LocalDateTime.of(2025, 12, 12, 19, 10),
            "ATIVO"
        ));
        voos.add(new Voo(
            "SGB003",
            "LIS",
            "MAD",
            LocalDateTime.of(2025, 12, 13, 7, 45),
            LocalDateTime.of(2025, 12, 13, 9, 0),
            "ATIVO"
        ));
    }

    @Override
    public List<Voo> obterVoosDisponiveis(CriteriosPesquisaVoosDTO criterios) {
        return voos.stream()
            .filter(v -> v.getOrigem().equalsIgnoreCase(criterios.getOrigem()))
            .filter(v -> v.getDestino().equalsIgnoreCase(criterios.getDestino()))
            .filter(v -> v.getPartidaUTC().toLocalDate().equals(criterios.getDataIda()))
            .collect(Collectors.toList());
    }
}
