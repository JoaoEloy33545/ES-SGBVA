package pt.isel.sgbva.repository.inmemory;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import pt.isel.sgbva.domain.Tarifa;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.repository.ITarifaRepository;

@Repository
public class TarifaRepositoryInMemory implements ITarifaRepository {

    private final Map<String, Tarifa> tarifas = new HashMap<>();

    public TarifaRepositoryInMemory() {
        tarifas.put("TP123", new Tarifa("T1", "Smart", BigDecimal.valueOf(120), "Alteração com taxa", "Sem reembolso", 10));
        tarifas.put("TP456", new Tarifa("T2", "Basic", BigDecimal.valueOf(90), "Sem alteração", "Sem reembolso", 0));
        tarifas.put("SGB001", new Tarifa("T3", "Flex", BigDecimal.valueOf(85), "Alteração gratuita", "Reembolso 50%", 8));
        tarifas.put("SGB002", new Tarifa("T4", "Basic", BigDecimal.valueOf(65), "Sem alteração", "Sem reembolso", 0));
        tarifas.put("SGB003", new Tarifa("T5", "Smart", BigDecimal.valueOf(110), "Alteração com taxa", "Reembolso parcial", 10));
    }

    @Override
    public Tarifa obterTarifaPorVoo(Voo voo) {
        return tarifas.getOrDefault(voo.getIdVoo(), new Tarifa("DEFAULT", "Default", BigDecimal.valueOf(100), "--", "--", 0));
    }
}
