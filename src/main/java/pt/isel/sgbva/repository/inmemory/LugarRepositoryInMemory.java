package pt.isel.sgbva.repository.inmemory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.Lugar;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.repository.ILugarRepository;

@Repository
public class LugarRepositoryInMemory implements ILugarRepository {

    private final Map<String, List<Lugar>> lugaresPorVoo = new HashMap<>();

    public LugarRepositoryInMemory() {
        List<Lugar> lugaresTp123 = new ArrayList<>();
        lugaresTp123.add(new Lugar("12A", "12", "A", "ECONOMICA", false));
        lugaresTp123.add(new Lugar("12B", "12", "B", "ECONOMICA", false));
        lugaresPorVoo.put("TP123", lugaresTp123);

        // Lugares para voo SGB001 (LIS -> OPO)
        List<Lugar> lugaresSgb001 = new ArrayList<>();
        lugaresSgb001.add(new Lugar("1A", "1", "A", "ECONOMICA", false));
        lugaresSgb001.add(new Lugar("1B", "1", "B", "ECONOMICA", false));
        lugaresSgb001.add(new Lugar("1C", "1", "C", "ECONOMICA", false));
        lugaresSgb001.add(new Lugar("2A", "2", "A", "ECONOMICA", false));
        lugaresSgb001.add(new Lugar("2B", "2", "B", "ECONOMICA", false));
        lugaresSgb001.add(new Lugar("2C", "2", "C", "ECONOMICA", false));
        lugaresPorVoo.put("SGB001", lugaresSgb001);

        // Lugares para voo SGB002 (LIS -> OPO)
        List<Lugar> lugaresSgb002 = new ArrayList<>();
        lugaresSgb002.add(new Lugar("1A", "1", "A", "ECONOMICA", false));
        lugaresSgb002.add(new Lugar("1B", "1", "B", "ECONOMICA", false));
        lugaresSgb002.add(new Lugar("1C", "1", "C", "ECONOMICA", false));
        lugaresSgb002.add(new Lugar("2A", "2", "A", "ECONOMICA", false));
        lugaresSgb002.add(new Lugar("2B", "2", "B", "ECONOMICA", false));
        lugaresSgb002.add(new Lugar("2C", "2", "C", "ECONOMICA", false));
        lugaresPorVoo.put("SGB002", lugaresSgb002);

        // Lugares para voo SGB003 (LIS -> MAD)
        List<Lugar> lugaresSgb003 = new ArrayList<>();
        lugaresSgb003.add(new Lugar("1A", "1", "A", "ECONOMICA", false));
        lugaresSgb003.add(new Lugar("1B", "1", "B", "ECONOMICA", false));
        lugaresSgb003.add(new Lugar("1C", "1", "C", "ECONOMICA", false));
        lugaresSgb003.add(new Lugar("2A", "2", "A", "ECONOMICA", false));
        lugaresSgb003.add(new Lugar("2B", "2", "B", "ECONOMICA", false));
        lugaresSgb003.add(new Lugar("2C", "2", "C", "ECONOMICA", false));
        lugaresPorVoo.put("SGB003", lugaresSgb003);
    }

    @Override
    public List<Lugar> obterLugaresDisponiveis(Voo voo) {
        return lugaresPorVoo.getOrDefault(voo.getIdVoo(), List.of()).stream()
            .filter(l -> !l.isReservado())
            .collect(Collectors.toList());
    }

    @Override
    public void reservarLugar(Voo voo, String idLugar) {
        List<Lugar> lugares = lugaresPorVoo.get(voo.getIdVoo());
        if (lugares == null) {
            throw new IllegalArgumentException("Sem lugares disponíveis.");
        }
        lugares.stream()
            .filter(l -> l.getId().equals(idLugar))
            .findFirst()
            .ifPresent(Lugar::reservar);
    }
}
