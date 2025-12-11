package pt.isel.sgbva.service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import pt.isel.sgbva.domain.Tarifa;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;
import pt.isel.sgbva.dto.VooDTO;
import pt.isel.sgbva.repository.ITarifaRepository;
import pt.isel.sgbva.repository.IVooRepository;

@Service
public class ReservaService implements IReservaService {

    private final IVooRepository vooRepository;
    private final ITarifaRepository tarifaRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

    public ReservaService(IVooRepository vooRepository, ITarifaRepository tarifaRepository) {
        this.vooRepository = Objects.requireNonNull(vooRepository);
        this.tarifaRepository = Objects.requireNonNull(tarifaRepository);
    }

    @Override
    public List<VooDTO> pesquisarVoos(CriteriosPesquisaVoosDTO criterios) {
        validarCriterios(criterios);
        List<Voo> voos = vooRepository.obterVoosDisponiveis(criterios);
        return voos.stream()
            .map(voo -> {
                Tarifa tarifa = tarifaRepository.obterTarifaPorVoo(voo);
                return new VooDTO(
                    voo.getIdVoo(),
                    voo.getOrigem(),
                    voo.getDestino(),
                    voo.getPartidaUTC().format(formatter),
                    voo.getChegadaUTC().format(formatter),
                    tarifa.getPrecoBase().multiply(
                        java.math.BigDecimal.valueOf(criterios.getNumPassageiros())
                    )
                );
            })
            .collect(Collectors.toList());
    }

    private void validarCriterios(CriteriosPesquisaVoosDTO criterios) {
        if (criterios == null || criterios.getOrigem() == null || criterios.getOrigem().isBlank()) {
            throw new IllegalArgumentException("Origem é obrigatória.");
        }
        if (criterios.getDestino() == null || criterios.getDestino().isBlank()) {
            throw new IllegalArgumentException("Destino é obrigatório.");
        }
        if (criterios.getDataIda() == null) {
            throw new IllegalArgumentException("Data de ida é obrigatória.");
        }
        if (criterios.getNumPassageiros() <= 0) {
            throw new IllegalArgumentException("Número de passageiros deve ser superior a zero.");
        }
    }
}
